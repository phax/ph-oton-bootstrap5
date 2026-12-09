/*
 * Copyright (C) 2025-2026 Philip Helger (www.helger.com)
 * philip[at]helger[dot]com
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *         http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

/**
 * Markdown editor with a server-side preview, used by the Java class
 * BootstrapMarkdownEditor. Whenever the preview tab is shown, the current
 * values of the enclosing form are POSTed to the preview URL and the returned
 * HTML fragment is shown in the preview pane. Nothing is stored.
 * Vanilla JS only - no jQuery.
 */
var phBootstrapMarkdownEditor = (function () {
  function _setMessage (ePane, sCSSClass, sText) {
    var eDiv = document.createElement ('div');
    eDiv.className = sCSSClass;
    eDiv.textContent = sText || '';
    ePane.replaceChildren (eDiv);
  }

  function _createBody (eTextArea) {
    var aParams = new URLSearchParams ();
    if (eTextArea.form) {
      // Send all string values of the form, so that the preview can consider
      // other fields as well (e.g. the message type)
      new FormData (eTextArea.form).forEach (function (aValue, sName) {
        if (typeof aValue === 'string')
          aParams.append (sName, aValue);
      });
    }
    else
      if (eTextArea.name)
        aParams.append (eTextArea.name, eTextArea.value);
    return aParams.toString ();
  }

  function _preview (eRoot) {
    var eTextArea = document.getElementById (eRoot.getAttribute ('data-ph-md-textarea'));
    var ePane = document.getElementById (eRoot.getAttribute ('data-ph-md-preview'));
    if (!eTextArea || !ePane)
      return;

    // Only the latest request may update the pane
    var sRequestID = String (parseInt (eRoot.getAttribute ('data-ph-md-request') || '0', 10) + 1);
    eRoot.setAttribute ('data-ph-md-request', sRequestID);
    var fIsCurrent = function () {
      return eRoot.getAttribute ('data-ph-md-request') === sRequestID;
    };

    _setMessage (ePane, 'text-body-secondary', eRoot.getAttribute ('data-ph-md-loading-text'));
    fetch (eRoot.getAttribute ('data-ph-md-preview-url'), {
      method: 'POST',
      credentials: 'same-origin',
      headers: { 'Content-Type': 'application/x-www-form-urlencoded;charset=UTF-8' },
      body: _createBody (eTextArea)
    }).then (function (aResponse) {
      if (!aResponse.ok)
        throw new Error ('HTTP status ' + aResponse.status);
      return aResponse.text ();
    }).then (function (sHTML) {
      if (!fIsCurrent ())
        return;
      if (sHTML.trim ().length === 0)
        _setMessage (ePane, 'text-body-secondary', eRoot.getAttribute ('data-ph-md-empty-text'));
      else
        ePane.innerHTML = sHTML;
    }, function (aError) {
      if (!fIsCurrent ())
        return;
      if (window.console)
        window.console.error ('Failed to create Markdown preview', aError);
      _setMessage (ePane, 'alert alert-danger', eRoot.getAttribute ('data-ph-md-error-text'));
    });
  }

  return {
    /**
     * Initialise the editor with the provided element ID.
     */
    init: function (sEditorID) {
      var eRoot = document.getElementById (sEditorID);
      if (!eRoot)
        return;
      var eTab = document.getElementById (eRoot.getAttribute ('data-ph-md-preview-tab'));
      if (eTab)
        eTab.addEventListener ('shown.bs.tab', function () {
          _preview (eRoot);
        });
    },
    /**
     * Explicitly refresh the preview of the editor with the provided element ID.
     */
    preview: function (sEditorID) {
      var eRoot = document.getElementById (sEditorID);
      if (eRoot)
        _preview (eRoot);
    }
  };
}) ();
