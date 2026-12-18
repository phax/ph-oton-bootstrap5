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

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Locale;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import com.helger.annotation.Nonempty;
import com.helger.annotation.concurrent.NotThreadSafe;
import com.helger.annotation.misc.Translatable;
import com.helger.annotation.style.UsedViaReflection;
import com.helger.base.charset.CharsetHelper;
import com.helger.base.codec.base64.Base64;
import com.helger.base.string.StringHelper;
import com.helger.css.property.CCSSProperties;
import com.helger.css.propertyvalue.CCSSValue;
import com.helger.html.hc.html.forms.HCCheckBox;
import com.helger.html.hc.html.forms.HCHiddenField;
import com.helger.html.hc.html.forms.HCTextArea;
import com.helger.html.hc.impl.HCNodeList;
import com.helger.html.jquery.JQuery;
import com.helger.html.js.EJSEvent;
import com.helger.mime.CMimeType;
import com.helger.mime.IMimeType;
import com.helger.mime.determine.MimeTypeDeterminator;
import com.helger.photon.ajax.decl.AjaxFunctionDeclaration;
import com.helger.photon.bootstrap5.CBootstrapCSS;
import com.helger.photon.bootstrap5.button.BootstrapSubmitButton;
import com.helger.photon.bootstrap5.form.BootstrapForm;
import com.helger.photon.bootstrap5.form.BootstrapFormGroup;
import com.helger.photon.bootstrap5.form.BootstrapFormHelper;
import com.helger.photon.bootstrap5.grid.BootstrapRow;
import com.helger.photon.bootstrap5.pages.AbstractBootstrapWebPage;
import com.helger.photon.bootstrap5.pages.BootstrapPagesMenuConfigurator;
import com.helger.photon.core.form.FormErrorList;
import com.helger.photon.core.form.RequestField;
import com.helger.photon.core.form.RequestFieldBoolean;
import com.helger.photon.uicore.css.CPageParam;
import com.helger.photon.uicore.html.select.HCCharsetSelect;
import com.helger.photon.uicore.icon.EDefaultIcon;
import com.helger.photon.uicore.page.EWebPageText;
import com.helger.photon.uicore.page.IWebPageExecutionContext;
import com.helger.servlet.response.EContentDispositionType;
import com.helger.text.IMultilingualText;
import com.helger.text.display.IHasDisplayTextWithArgs;
import com.helger.text.locale.LocaleFormatter;
import com.helger.text.resolve.DefaultTextResolver;
import com.helger.text.util.TextHelper;
import com.helger.web.scope.IRequestWebScopeWithoutResponse;
import com.helger.web.scope.singleton.AbstractSessionWebSingleton;

/**
 * Base64 decoder
 *
 * @author Philip Helger
 * @param <WPECTYPE>
 *        Web Page Execution Context type
 * @since 8.3.2
 */
@NotThreadSafe
public class BasePageUtilsBase64Decode <WPECTYPE extends IWebPageExecutionContext> extends
                                       AbstractBootstrapWebPage <WPECTYPE>
{
  @Translatable
  protected enum EText implements IHasDisplayTextWithArgs
  {
    ERR_CHARSET_REQUIRED ("Um das Ergebnis als String anzuzeigen, muss ein Zeichensatz ausgewählt werden!",
                          "To show result as String, a Charset must be selected!"),
    ERR_DECODE_EMPTY ("Bitte geben Sie einen String zum Dekodieren an!",
                      "Please provide a String to decode!"),
    ERR_NOT_BASE64 ("Der angegebene String ist nicht Base64-kodiert!",
                    "The provided String to decode is not Base64 encoded!"),
    MSG_DECODED ("Der Inhalt wurde von {0} Zeichen in {1} Bytes (={2}) dekodiert!",
                 "Content decoded from {0} characters to {1} bytes (={2})!"),
    MSG_SHOWING_IN_CHARSET (" Das Ergebnis wird im Zeichensatz ''{0}'' angezeigt",
                            " Showing result in charset ''{0}''"),
    MSG_DOWNLOAD ("Dekodierte Ergebnisdatei herunterladen", "Download decoded result file"),
    MSG_CONTENT ("Zu dekodierender Inhalt", "Content to decode"),
    MSG_CONTENT_PLACEHOLDER ("Base64-kodierter Text", "Text to be Base64 decoded"),
    MSG_SHOW_AS_STRING ("Ergebnis als String anzeigen?", "Show result as String?"),
    MSG_CHARSET ("Zeichensatz", "Charset"),
    MSG_BUTTON_DECODE ("Base64-dekodierte Version erstellen", "Create Base64 decoded version");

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

  public static class Decoded extends AbstractSessionWebSingleton
  {
    private byte [] m_aData;
    private IMimeType m_aMimeType;

    @Deprecated (forRemoval = false)
    @UsedViaReflection
    public Decoded ()
    {}

    @NonNull
    public static Decoded getInstance ()
    {
      return getSessionSingleton (Decoded.class);
    }

    public void setData (final byte @Nullable [] aData, @Nullable final IMimeType aMimeType)
    {
      m_aData = aData;
      m_aMimeType = aMimeType;
    }

    public boolean hasData ()
    {
      return m_aData != null && m_aMimeType != null;
    }
  }

  private static final String FIELD_CHARSET = "charset";
  private static final String FIELD_DECODE = "decode";
  private static final String FIELD_SHOW_AS_STRING = "showasstring";
  private static final boolean DEFAULT_SHOW_AS_STRING = false;
  private static final AjaxFunctionDeclaration AJAX_GET_DECODED;

  static
  {
    AJAX_GET_DECODED = addAjax ((aRequestScope, aAjaxResponse) -> {
      final Decoded aDecoded = Decoded.getInstance ();
      if (aDecoded.hasData ())
      {
        aAjaxResponse.setContent (aDecoded.m_aData);
        aAjaxResponse.setMimeType (aDecoded.m_aMimeType);
        aAjaxResponse.setContentDispositionType (EContentDispositionType.ATTACHMENT);
        aAjaxResponse.setContentDispositionFilename ("base64-decoded-file.dat");
        aAjaxResponse.disableCaching ();
      }
      else
        aAjaxResponse.createBadRequest ();
    });
  }

  public BasePageUtilsBase64Decode (@NonNull @Nonempty final String sID)
  {
    super (sID, EWebPageText.PAGE_NAME_UTILS_BASE64_DECODE.getAsMLT ());
  }

  public BasePageUtilsBase64Decode (@NonNull @Nonempty final String sID, @NonNull final String sName)
  {
    super (sID, sName);
  }

  public BasePageUtilsBase64Decode (@NonNull @Nonempty final String sID,
                                    @NonNull final String sName,
                                    @Nullable final String sDescription)
  {
    super (sID, sName, sDescription);
  }

  public BasePageUtilsBase64Decode (@NonNull @Nonempty final String sID,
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
    return BootstrapPagesMenuConfigurator.MENU_ADMIN_UTILS_BASE64_DECODE;
  }

  @Override
  public void fillContent (@NonNull final WPECTYPE aWPEC)
  {
    final Locale aDisplayLocale = aWPEC.getDisplayLocale ();
    final HCNodeList aNodeList = aWPEC.getNodeList ();
    final IRequestWebScopeWithoutResponse aRequestScope = aWPEC.getRequestScope ();

    final boolean bShowAsString = aWPEC.params ().isCheckBoxChecked (FIELD_SHOW_AS_STRING, DEFAULT_SHOW_AS_STRING);

    final FormErrorList aFormErrors = new FormErrorList ();
    if (aWPEC.params ().hasStringValue (CPageParam.PARAM_ACTION, CPageParam.ACTION_PERFORM))
    {
      final String sCharset = aWPEC.params ().getAsString (FIELD_CHARSET);
      final Charset aCharset = CharsetHelper.getCharsetFromNameOrNull (sCharset);
      final String sDecode = aWPEC.params ().getAsString (FIELD_DECODE);

      if (aCharset == null && bShowAsString)
        aFormErrors.addFieldError (FIELD_CHARSET, EText.ERR_CHARSET_REQUIRED.getDisplayText (aDisplayLocale));

      if (StringHelper.isEmpty (sDecode))
        aFormErrors.addFieldError (FIELD_DECODE, EText.ERR_DECODE_EMPTY.getDisplayText (aDisplayLocale));

      byte [] aDecoded = null;
      if (aFormErrors.isEmpty ())
      {
        aDecoded = Base64.safeDecode (sDecode);
        if (aDecoded == null)
          aFormErrors.addFieldError (FIELD_DECODE, EText.ERR_NOT_BASE64.getDisplayText (aDisplayLocale));
      }

      if (aFormErrors.isEmpty ())
      {
        aNodeList.addChild (success (EText.MSG_DECODED.getDisplayTextWithArgs (aDisplayLocale,
                                                                Integer.valueOf (sDecode.length ()),
                                                                Integer.valueOf (aDecoded.length),
                                                                LocaleFormatter.getFormattedPercent ((double) aDecoded.length /
                                                                                                     sDecode.length (),
                                                                                                     2,
                                                                                                     aDisplayLocale)) +
                                     (bShowAsString ? EText.MSG_SHOWING_IN_CHARSET.getDisplayTextWithArgs (aDisplayLocale,
                                                                                                          aCharset.name ())
                                                    : "")));
        if (bShowAsString)
        {
          // Show as string
          final String sDecoded = new String (aDecoded, aCharset);
          final HCTextArea aTextArea = new HCTextArea ().setReadOnly (true)
                                                        .setValue (sDecoded)
                                                        .addStyle (CCSSProperties.FONT_FAMILY.newValue (CCSSValue.MONOSPACE));
          BootstrapFormHelper.markAsFormControl (aTextArea);
          aNodeList.addChild (aTextArea);
        }
        else
        {
          // Publish for download
          IMimeType aMimeType = MimeTypeDeterminator.getInstance ().getMimeTypeFromBytes (aDecoded, null);
          if (aMimeType == null)
            aMimeType = CMimeType.APPLICATION_OCTET_STREAM;

          // Remember in session
          Decoded.getInstance ().setData (aDecoded, aMimeType);

          // Print download link
          aNodeList.addChild (success (a (AJAX_GET_DECODED.getInvocationURL (aRequestScope)).addChild (EText.MSG_DOWNLOAD.getDisplayText (aDisplayLocale))));
        }
      }
    }

    if (aFormErrors.isNotEmpty ())
      aNodeList.addChild (getUIHandler ().createIncorrectInputBox (aWPEC));

    final BootstrapForm aForm = aNodeList.addAndReturnChild (getUIHandler ().createFormSelf (aWPEC));
    aForm.setEncTypeFileUpload ();
    aForm.addChild (new HCHiddenField (CPageParam.PARAM_ACTION, CPageParam.ACTION_PERFORM));
    aForm.addFormGroup (new BootstrapFormGroup ().setLabelMandatory (EText.MSG_CONTENT.getDisplayText (aDisplayLocale))
                                                 .setCtrl (new HCTextArea (new RequestField (FIELD_DECODE)).setRows (10)
                                                                                                           .addClass (CBootstrapCSS.FONT_MONOSPACE)
                                                                                                           .setPlaceholder (EText.MSG_CONTENT_PLACEHOLDER.getDisplayText (aDisplayLocale)))
                                                 .setErrorList (aFormErrors.getListOfField (FIELD_DECODE)));

    final HCCheckBox aShowAsString = new HCCheckBox (new RequestFieldBoolean (FIELD_SHOW_AS_STRING,
                                                                              DEFAULT_SHOW_AS_STRING));
    aForm.addFormGroup (new BootstrapFormGroup ().setLabel (EText.MSG_SHOW_AS_STRING.getDisplayText (aDisplayLocale))
                                                 .setCtrl (aShowAsString)
                                                 .setErrorList (aFormErrors.getListOfField (FIELD_SHOW_AS_STRING)));
    aForm.addFormGroup (new BootstrapFormGroup ().setLabel (EText.MSG_CHARSET.getDisplayText (aDisplayLocale))
                                                 .setCtrl (new HCCharsetSelect (new RequestField (FIELD_CHARSET,
                                                                                                  StandardCharsets.UTF_8.name ()),
                                                                                true,
                                                                                aDisplayLocale))
                                                 .setErrorList (aFormErrors.getListOfField (FIELD_CHARSET)));
    final BootstrapRow aCharsetRow = (BootstrapRow) aForm.getLastChild ();
    if (!bShowAsString)
      aCharsetRow.addStyle (CCSSProperties.DISPLAY_NONE);
    aShowAsString.addEventHandler (EJSEvent.CLICK, JQuery.idRef (aCharsetRow).toggle ());
    aForm.addChild (new BootstrapSubmitButton ().addChild (EText.MSG_BUTTON_DECODE.getDisplayText (aDisplayLocale)).setIcon (EDefaultIcon.YES));
  }
}
