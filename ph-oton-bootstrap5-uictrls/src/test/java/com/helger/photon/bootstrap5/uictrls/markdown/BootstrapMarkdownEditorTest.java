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
package com.helger.photon.bootstrap5.uictrls.markdown;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.Locale;

import org.jspecify.annotations.NonNull;
import org.junit.Rule;
import org.junit.Test;

import com.helger.html.hc.IHCNode;
import com.helger.html.hc.config.HCConversionSettings;
import com.helger.html.hc.config.HCSettings;
import com.helger.html.hc.html.forms.HCCtrlHelper;
import com.helger.html.hc.html.forms.HCTextArea;
import com.helger.html.hc.render.HCRenderer;
import com.helger.photon.app.mock.PhotonAppWebTestRule;
import com.helger.url.SimpleURL;

/**
 * Test class for class {@link BootstrapMarkdownEditor}.
 *
 * @author Philip Helger
 */
public final class BootstrapMarkdownEditorTest
{
  @Rule
  public final PhotonAppWebTestRule m_aRule = new PhotonAppWebTestRule ();

  @NonNull
  private static String _getAsHTMLString (@NonNull final IHCNode aNode)
  {
    final HCConversionSettings aCS = HCSettings.getConversionSettingsWithoutNamespaces ().getClone ();
    aCS.setXMLWriterSettingsOptimized (true);
    return HCRenderer.getAsHTMLString (aNode, aCS);
  }

  @Test
  public void testBasic ()
  {
    final HCTextArea aTextArea = new HCTextArea ("msg");
    final BootstrapMarkdownEditor aEditor = new BootstrapMarkdownEditor (aTextArea,
                                                                         new SimpleURL ("/ajax/preview"),
                                                                         Locale.ENGLISH);
    // The text area must be part of the structure before rendering, so that form groups find it
    assertTrue (HCCtrlHelper.getAllHCControls (aEditor).contains (aTextArea));

    final String sHTML = _getAsHTMLString (aEditor);
    assertTrue (sHTML, sHTML.contains ("class=\"nav nav-tabs\""));
    assertTrue (sHTML, sHTML.contains ("data-bs-toggle=\"tab\""));
    assertTrue (sHTML, sHTML.contains (">Write</a>"));
    assertTrue (sHTML, sHTML.contains (">Preview</a>"));
    assertTrue (sHTML, sHTML.contains ("class=\"tab-content pt-2\""));
    assertTrue (sHTML, sHTML.contains ("data-ph-md-preview-url=\"/ajax/preview\""));
    assertTrue (sHTML, sHTML.contains ("data-ph-md-textarea=\"" + aTextArea.getID () + "\""));
    assertTrue (sHTML, sHTML.contains ("data-ph-md-empty-text=\"There is nothing to preview.\""));
    assertTrue (sHTML, sHTML.contains ("phBootstrapMarkdownEditor.init('" + aEditor.getID () + "')"));
    // Bootstrap 5 markup only
    assertFalse (sHTML, sHTML.contains ("data-toggle="));
  }

  @Test
  public void testCustomTexts ()
  {
    final BootstrapMarkdownEditor aEditor = new BootstrapMarkdownEditor (new HCTextArea ("msg"),
                                                                         new SimpleURL ("/ajax/preview"),
                                                                         Locale.ENGLISH).setWriteLabel ("Edit")
                                                                                        .setPreviewLabel ("Show");
    final String sHTML = _getAsHTMLString (aEditor);
    assertTrue (sHTML, sHTML.contains (">Edit</a>"));
    assertTrue (sHTML, sHTML.contains (">Show</a>"));
  }

  @Test
  public void testJSIsVanilla ()
  {
    final BootstrapMarkdownEditor aEditor = new BootstrapMarkdownEditor (new HCTextArea ("msg"),
                                                                         new SimpleURL ("/ajax/preview"),
                                                                         Locale.ENGLISH);
    final String sJS = aEditor.jsPreview ().getJSCode ();
    assertEquals ("phBootstrapMarkdownEditor.preview('" + aEditor.getID () + "');", sJS);
    assertFalse (sJS, sJS.contains ("$("));
  }
}
