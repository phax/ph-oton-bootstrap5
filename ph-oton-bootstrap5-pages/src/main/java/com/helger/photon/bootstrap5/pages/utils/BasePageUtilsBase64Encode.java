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
package com.helger.photon.bootstrap5.pages.utils;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Locale;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import com.helger.annotation.Nonempty;
import com.helger.annotation.concurrent.NotThreadSafe;
import com.helger.annotation.misc.Translatable;
import com.helger.annotation.style.UsedViaReflection;
import com.helger.base.charset.EUnicodeBOM;
import com.helger.base.codec.base64.Base64;
import com.helger.base.string.StringCount;
import com.helger.base.string.StringHelper;
import com.helger.html.hc.html.forms.HCCheckBox;
import com.helger.html.hc.html.forms.HCHiddenField;
import com.helger.html.hc.html.forms.HCTextArea;
import com.helger.html.hc.impl.HCNodeList;
import com.helger.mime.CMimeType;
import com.helger.photon.ajax.decl.AjaxFunctionDeclaration;
import com.helger.photon.bootstrap5.CBootstrapCSS;
import com.helger.photon.bootstrap5.button.BootstrapSubmitButton;
import com.helger.photon.bootstrap5.form.BootstrapForm;
import com.helger.photon.bootstrap5.form.BootstrapFormGroup;
import com.helger.photon.bootstrap5.form.BootstrapFormHelper;
import com.helger.photon.bootstrap5.nav.BootstrapTabBox;
import com.helger.photon.bootstrap5.pages.AbstractBootstrapWebPage;
import com.helger.photon.bootstrap5.pages.BootstrapPagesMenuConfigurator;
import com.helger.photon.bootstrap5.uictrls.ext.BootstrapFileUpload;
import com.helger.photon.core.form.FormErrorList;
import com.helger.photon.core.form.RequestField;
import com.helger.photon.core.form.RequestFieldBoolean;
import com.helger.photon.uicore.css.CPageParam;
import com.helger.photon.uicore.icon.EDefaultIcon;
import com.helger.photon.uicore.page.EWebPageText;
import com.helger.photon.uicore.page.IWebPageExecutionContext;
import com.helger.servlet.response.EContentDispositionType;
import com.helger.text.IMultilingualText;
import com.helger.text.display.IHasDisplayTextWithArgs;
import com.helger.text.locale.LocaleFormatter;
import com.helger.text.resolve.DefaultTextResolver;
import com.helger.text.util.TextHelper;
import com.helger.web.fileupload.IFileItem;
import com.helger.web.scope.IRequestWebScopeWithoutResponse;
import com.helger.web.scope.singleton.AbstractSessionWebSingleton;

/**
 * Base64 encoder
 *
 * @author Philip Helger
 * @param <WPECTYPE>
 *        Web Page Execution Context type
 * @since 8.3.2
 */
@NotThreadSafe
public class BasePageUtilsBase64Encode <WPECTYPE extends IWebPageExecutionContext> extends
                                       AbstractBootstrapWebPage <WPECTYPE>
{
  @Translatable
  protected enum EText implements IHasDisplayTextWithArgs
  {
    ERR_NO_FILE ("Es wurde keine Datei ausgewählt", "No file was selected"),
    ERR_NO_TEXT ("Es wurde kein Text zum Kodieren angegeben", "No text to encode was provided"),
    MSG_BOM ("Die ausgewählte Datei enthält ein BOM: {0}", "The selected file contains a BOM: {0}"),
    MSG_FILE_ENCODED ("Die Datei ''{0}'' wurde von {1} Bytes in {2} Zeichen (={3}) kodiert!",
                      "File ''{0}'' was encoded from {1} bytes to {2} characters (={3})!"),
    MSG_TEXT_ENCODED ("Der hochgeladene Text wurde von {0} Bytes in {1} Zeichen (={2}) kodiert!",
                      "Uploaded text was encoded from {0} bytes to {1} characters (={2})!"),
    MSG_DOWNLOAD ("Kodierte Ergebnisdatei herunterladen", "Download encoded result file"),
    MSG_FILE ("Zu kodierende Datei", "File to encode"),
    MSG_NO_FILE_SELECTED ("Keine Datei ausgewählt", "No file selected"),
    MSG_SHOW_AS_STRING ("Ergebnis als String anzeigen?", "Show result as String?"),
    MSG_BUTTON_ENCODE ("Base64-kodierte Version erstellen", "Create Base64 encoded version"),
    MSG_TAB_FILE ("Datei hochladen", "Upload file"),
    MSG_TEXT ("Zu kodierender Text", "Text to encode"),
    MSG_TEXT_PLACEHOLDER ("Text, der Base64-kodiert werden soll", "Text to be Base64 encoded"),
    MSG_TAB_TEXT ("Text zum Kodieren eingeben", "Edit text to encode");

    private final IMultilingualText m_aTP;

    EText (@NonNull final String sDE, @NonNull final String sEN)
    {
      m_aTP = TextHelper.create_DE_EN (sDE, sEN);
    }

    @Nullable
    public String getDisplayText (@NonNull final Locale aContentLocale)
    {
      return DefaultTextResolver.getTextStatic (this, m_aTP, aContentLocale);
    }
  }

  public static class Encoded extends AbstractSessionWebSingleton
  {
    private String m_sData;

    @Deprecated (forRemoval = false)
    @UsedViaReflection
    public Encoded ()
    {}

    @NonNull
    public static Encoded getInstance ()
    {
      return getSessionSingleton (Encoded.class);
    }

    public void setData (@Nullable final String sData)
    {
      m_sData = sData;
    }

    public boolean hasData ()
    {
      return m_sData != null;
    }
  }

  private static final String PARAM_TAB = "tab";
  private static final String FIELD_FILE = "file";
  private static final String FIELD_TEXT = "text";
  private static final String FIELD_SHOW_AS_STRING = "showasstring";
  private static final boolean DEFAULT_SHOW_AS_STRING = true;
  private static final AjaxFunctionDeclaration AJAX_GET_ENCODED;

  static
  {
    AJAX_GET_ENCODED = addAjax ((aRequestScope, aAjaxResponse) -> {
      final Encoded aEncoded = Encoded.getInstance ();
      if (aEncoded.hasData ())
      {
        aAjaxResponse.setContentAndCharset (aEncoded.m_sData, StandardCharsets.UTF_8);
        aAjaxResponse.setMimeType (CMimeType.TEXT_PLAIN);
        aAjaxResponse.setContentDispositionType (EContentDispositionType.ATTACHMENT);
        aAjaxResponse.setContentDispositionFilename ("base64-encoded-file.txt");
        aAjaxResponse.disableCaching ();
      }
      else
        aAjaxResponse.createBadRequest ();
    });
  }

  public BasePageUtilsBase64Encode (@NonNull @Nonempty final String sID)
  {
    super (sID, EWebPageText.PAGE_NAME_UTILS_BASE64_ENCODE.getAsMLT ());
  }

  public BasePageUtilsBase64Encode (@NonNull @Nonempty final String sID, @NonNull final String sName)
  {
    super (sID, sName);
  }

  public BasePageUtilsBase64Encode (@NonNull @Nonempty final String sID,
                                    @NonNull final String sName,
                                    @Nullable final String sDescription)
  {
    super (sID, sName, sDescription);
  }

  public BasePageUtilsBase64Encode (@NonNull @Nonempty final String sID,
                                    @NonNull final IMultilingualText aName,
                                    @Nullable final IMultilingualText aDescription)
  {
    super (sID, aName, aDescription);
  }

  @Override
  @NonNull
  @Nonempty
  public String getHelpID ()
  {
    return BootstrapPagesMenuConfigurator.MENU_ADMIN_UTILS_BASE64_ENCODE;
  }

  @Override
  public void fillContent (@NonNull final WPECTYPE aWPEC)
  {
    final Locale aDisplayLocale = aWPEC.getDisplayLocale ();
    final HCNodeList aNodeList = aWPEC.getNodeList ();
    final IRequestWebScopeWithoutResponse aRequestScope = aWPEC.getRequestScope ();

    // Default for UI
    final String sTab = aWPEC.params ().getAsString (PARAM_TAB);
    final boolean bFileSelected = StringHelper.isEmpty (sTab) || FIELD_FILE.equals (sTab);

    final FormErrorList aFormErrors = new FormErrorList ();
    if (aWPEC.params ().hasStringValue (CPageParam.PARAM_ACTION, CPageParam.ACTION_PERFORM))
    {
      final IFileItem aFile = aWPEC.params ().getAsFileItem (FIELD_FILE);
      final String sText = aWPEC.params ().getAsString (FIELD_TEXT);
      final boolean bShowAsString = aWPEC.params ().isCheckBoxChecked (FIELD_SHOW_AS_STRING, DEFAULT_SHOW_AS_STRING);

      byte [] aBytesToEncode = null;
      if (bFileSelected)
      {
        if (aFile == null || StringHelper.isEmpty (aFile.getNameSecure ()))
          aFormErrors.addFieldError (FIELD_FILE, EText.ERR_NO_FILE.getDisplayText (aDisplayLocale));
        else
          aBytesToEncode = aFile.directGet ();
      }
      else
      {
        if (StringHelper.isEmpty (sText))
          aFormErrors.addFieldError (FIELD_TEXT, EText.ERR_NO_TEXT.getDisplayText (aDisplayLocale));
        else
          aBytesToEncode = sText.getBytes (StandardCharsets.UTF_8);
      }

      if (aBytesToEncode != null)
      {
        final int nOfs = 0;
        final int nLen = aBytesToEncode.length;
        final EUnicodeBOM eBOM = EUnicodeBOM.getFromBytesOrNull (aBytesToEncode);
        if (eBOM != null)
          aNodeList.addChild (warn (EText.MSG_BOM.getDisplayTextWithArgs (aDisplayLocale, eBOM.name ())));

        String sEncoded;
        try
        {
          sEncoded = Base64.encodeBytes (aBytesToEncode, nOfs, nLen, Base64.DO_BREAK_LINES);
        }
        catch (final IOException ex)
        {
          sEncoded = "";
        }
        final Integer aBytesCount = Integer.valueOf (aBytesToEncode.length);
        final Integer aCharCount = Integer.valueOf (sEncoded.length ());
        final String sPercent = LocaleFormatter.getFormattedPercent ((double) sEncoded.length () /
                                                                     aBytesToEncode.length,
                                                                     2,
                                                                     aDisplayLocale);
        aNodeList.addChild (success (aFile != null ? EText.MSG_FILE_ENCODED.getDisplayTextWithArgs (aDisplayLocale,
                                                                                                    aFile.getNameSecure (),
                                                                                                    aBytesCount,
                                                                                                    aCharCount,
                                                                                                    sPercent)
                                                   : EText.MSG_TEXT_ENCODED.getDisplayTextWithArgs (aDisplayLocale,
                                                                                                    aBytesCount,
                                                                                                    aCharCount,
                                                                                                    sPercent)));

        if (bShowAsString)
        {
          // Show as string
          final int nLines = StringCount.getLineCount (sEncoded);

          final HCTextArea aTextArea = new HCTextArea ("result").setReadOnly (true)
                                                                .setRows (Math.max (nLines, 5))
                                                                .setValue (sEncoded)
                                                                .addClass (CBootstrapCSS.FONT_MONOSPACE)
                                                                .addClass (CBootstrapCSS.MB_3);
          BootstrapFormHelper.markAsFormControl (aTextArea);
          aNodeList.addChild (aTextArea);
        }
        else
        {
          // Publish for download

          // Remember in session
          Encoded.getInstance ().setData (sEncoded);

          // Print download link
          aNodeList.addChild (success (a (AJAX_GET_ENCODED.getInvocationURL (aRequestScope)).addChild (EText.MSG_DOWNLOAD.getDisplayText (aDisplayLocale))));
        }
      }
    }

    if (aFormErrors.isNotEmpty ())
      aNodeList.addChild (getUIHandler ().createIncorrectInputBox (aWPEC));

    final BootstrapTabBox aTabBox = aNodeList.addAndReturnChild (new BootstrapTabBox ());

    {
      final BootstrapForm aForm = getUIHandler ().createFormSelf (aWPEC);
      aForm.setEncTypeFileUpload ();
      aForm.addChild (new HCHiddenField (CPageParam.PARAM_ACTION, CPageParam.ACTION_PERFORM));
      aForm.addChild (new HCHiddenField (PARAM_TAB, FIELD_FILE));
      aForm.addFormGroup (new BootstrapFormGroup ().setLabelMandatory (EText.MSG_FILE.getDisplayText (aDisplayLocale))
                                                   .setCtrl (new BootstrapFileUpload (FIELD_FILE, aDisplayLocale)
                                                                                                                 .setCustomPlaceholder (EText.MSG_NO_FILE_SELECTED.getDisplayText (aDisplayLocale)))
                                                   .setErrorList (aFormErrors.getListOfField (FIELD_FILE)));

      aForm.addFormGroup (new BootstrapFormGroup ().setLabel (EText.MSG_SHOW_AS_STRING.getDisplayText (aDisplayLocale))
                                                   .setCtrl (new HCCheckBox (new RequestFieldBoolean (FIELD_SHOW_AS_STRING,
                                                                                                      DEFAULT_SHOW_AS_STRING)))
                                                   .setErrorList (aFormErrors.getListOfField (FIELD_SHOW_AS_STRING)));

      aForm.addChild (new BootstrapSubmitButton ().addChild (EText.MSG_BUTTON_ENCODE.getDisplayText (aDisplayLocale))
                                                  .setIcon (EDefaultIcon.YES));
      aTabBox.addTab ("file", EText.MSG_TAB_FILE.getDisplayText (aDisplayLocale), aForm, bFileSelected);
    }

    {
      final BootstrapForm aForm = getUIHandler ().createFormSelf (aWPEC);
      aForm.addChild (new HCHiddenField (CPageParam.PARAM_ACTION, CPageParam.ACTION_PERFORM));
      aForm.addChild (new HCHiddenField (PARAM_TAB, FIELD_TEXT));
      aForm.addFormGroup (new BootstrapFormGroup ().setLabelMandatory (EText.MSG_TEXT.getDisplayText (aDisplayLocale))
                                                   .setCtrl (new HCTextArea (new RequestField (FIELD_TEXT)).setRows (10)
                                                                                                           .addClass (CBootstrapCSS.FONT_MONOSPACE)
                                                                                                           .setPlaceholder (EText.MSG_TEXT_PLACEHOLDER.getDisplayText (aDisplayLocale)))
                                                   .setErrorList (aFormErrors.getListOfField (FIELD_TEXT)));

      aForm.addFormGroup (new BootstrapFormGroup ().setLabel (EText.MSG_SHOW_AS_STRING.getDisplayText (aDisplayLocale))
                                                   .setCtrl (new HCCheckBox (new RequestFieldBoolean (FIELD_SHOW_AS_STRING,
                                                                                                      DEFAULT_SHOW_AS_STRING)))
                                                   .setErrorList (aFormErrors.getListOfField (FIELD_SHOW_AS_STRING)));

      aForm.addChild (new BootstrapSubmitButton ().addChild (EText.MSG_BUTTON_ENCODE.getDisplayText (aDisplayLocale))
                                                  .setIcon (EDefaultIcon.YES));
      aTabBox.addTab ("text", EText.MSG_TAB_TEXT.getDisplayText (aDisplayLocale), aForm, !bFileSelected);
    }
  }
}
