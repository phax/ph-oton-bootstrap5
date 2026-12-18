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
package com.helger.photon.bootstrap5.pages.settings;

import java.time.LocalDateTime;
import java.util.Locale;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import com.helger.annotation.Nonempty;
import com.helger.annotation.concurrent.NotThreadSafe;
import com.helger.annotation.misc.Translatable;
import com.helger.annotation.style.OverrideOnDemand;
import com.helger.base.state.EChange;
import com.helger.base.string.StringHelper;
import com.helger.datetime.format.PDTToString;
import com.helger.html.hc.html.IHCElementWithChildren;
import com.helger.html.hc.html.forms.HCHiddenField;
import com.helger.html.hc.impl.HCNodeList;
import com.helger.photon.ajax.decl.AjaxFunctionDeclaration;
import com.helger.photon.bootstrap5.buttongroup.BootstrapButtonToolbar;
import com.helger.photon.bootstrap5.ext.BootstrapSystemMessage;
import com.helger.photon.bootstrap5.form.BootstrapForm;
import com.helger.photon.bootstrap5.form.BootstrapFormGroup;
import com.helger.photon.bootstrap5.grid.BootstrapGridSpec;
import com.helger.photon.bootstrap5.pages.AbstractBootstrapWebPage;
import com.helger.photon.bootstrap5.pages.BootstrapPagesMenuConfigurator;
import com.helger.photon.bootstrap5.uictrls.markdown.BootstrapMarkdownEditor;
import com.helger.photon.core.EPhotonCoreText;
import com.helger.photon.core.form.RequestField;
import com.helger.photon.mgrs.PhotonBasicManager;
import com.helger.photon.mgrs.sysmsg.ESystemMessageType;
import com.helger.photon.mgrs.sysmsg.ISystemMessageManager;
import com.helger.photon.uicore.css.CPageParam;
import com.helger.photon.uicore.html.select.HCSystemMessageTypeSelect;
import com.helger.photon.uicore.icon.EDefaultIcon;
import com.helger.photon.uicore.page.EWebPageText;
import com.helger.photon.uicore.page.IWebPageExecutionContext;
import com.helger.photon.uictrls.autosize.HCTextAreaAutosize;
import com.helger.text.IMultilingualText;
import com.helger.text.display.IHasDisplayTextWithArgs;
import com.helger.text.resolve.DefaultTextResolver;
import com.helger.text.util.TextHelper;

@NotThreadSafe
public class BasePageSettingsSystemMessage <WPECTYPE extends IWebPageExecutionContext> extends
                                           AbstractBootstrapWebPage <WPECTYPE>
{
  @Translatable
  protected enum EText implements IHasDisplayTextWithArgs
  {
    LABEL_SEVERITY ("Typ", "Severity"),
    LABEL_MESSAGE ("Nachricht", "Message"),
    SAVE_SUCCESS ("Die neue Systemnachricht wurde erfolgreich gespeichert",
                  "The new system message was saved successfully."),
    RESET_SUCCESS ("Die Systemnachricht wurde erfolgreich zurückgesetzt", "The system message was reset successfully."),
    BUTTON_RESET ("Systemnachricht zurücksetzen", "Reset system message"),
    LAST_UPDATE ("Letzte Aktualisierung: {0}", "Last update: {0}"),
    CURRENT_MESSAGE_TYPE ("Aktuelle Systemnachricht vom Typ ''{0}''", "Current system message of type ''{0}''"),
    NO_SYSTEM_MESSAGE ("Keine Systemnachricht gesetzt.", "No system message present.");

    private final IMultilingualText m_aTP;

    EText (final String sDE, final String sEN)
    {
      m_aTP = TextHelper.create_DE_EN (sDE, sEN);
    }

    @Nullable
    public String getDisplayText (@NonNull final Locale aContentLocale)
    {
      return DefaultTextResolver.getTextStatic (this, m_aTP, aContentLocale);
    }
  }

  private static final String FIELD_SEVERITY = "msgtype";
  private static final String FIELD_MESSAGE = "msg";

  /**
   * Render the preview of the system message currently being edited, without storing it.
   */
  private static final AjaxFunctionDeclaration AJAX_PREVIEW = addAjax ((aRequestScope, aAjaxResponse) -> {
    final ESystemMessageType eMessageType = ESystemMessageType.getFromIDOrDefault (aRequestScope.params ()
                                                                                                .getAsString (FIELD_SEVERITY));
    final String sMessage = aRequestScope.params ().getAsString (FIELD_MESSAGE);
    aAjaxResponse.htmlSimple (BootstrapSystemMessage.create (eMessageType, sMessage)).disableCaching ();
  });

  public BasePageSettingsSystemMessage (@NonNull @Nonempty final String sID)
  {
    super (sID, EWebPageText.PAGE_NAME_SETTINGS_SYSTEMMESSAGE.getAsMLT ());
  }

  public BasePageSettingsSystemMessage (@NonNull @Nonempty final String sID, @NonNull final String sName)
  {
    super (sID, sName);
  }

  public BasePageSettingsSystemMessage (@NonNull @Nonempty final String sID,
                                        @NonNull final String sName,
                                        @Nullable final String sDescription)
  {
    super (sID, sName, sDescription);
  }

  public BasePageSettingsSystemMessage (@NonNull @Nonempty final String sID,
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
    return BootstrapPagesMenuConfigurator.MENU_ADMIN_SETTINGS_SYSTEMMESSAGE;
  }

  /**
   * @param aWPEC
   *        Current execution context
   * @return May be <code>null</code>
   */
  @Nullable
  @OverrideOnDemand
  protected IHCElementWithChildren <?> renderCurrentSystemMessage (@NonNull final WPECTYPE aWPEC)
  {
    return BootstrapSystemMessage.createDefault ();
  }

  @Override
  public void fillContent (@NonNull final WPECTYPE aWPEC)
  {
    final Locale aDisplayLocale = aWPEC.getDisplayLocale ();
    final HCNodeList aNodeList = aWPEC.getNodeList ();
    final ISystemMessageManager aSystemMsgMgr = PhotonBasicManager.getSystemMessageMgr ();

    boolean bShowList = true;
    if (aWPEC.hasAction (CPageParam.ACTION_EDIT))
    {
      if (aWPEC.hasSubAction (CPageParam.ACTION_SAVE))
      {
        if (getCSRFHandler ().checkCSRFNonce (aWPEC).isContinue ())
        {
          // Save message
          final ESystemMessageType eNewMessageType = ESystemMessageType.getFromIDOrDefault (aWPEC.params ()
                                                                                                 .getAsString (FIELD_SEVERITY));
          final String sNewMessage = aWPEC.params ().getAsString (FIELD_MESSAGE);
          final EChange eChange = aSystemMsgMgr.setSystemMessage (eNewMessageType, sNewMessage);
          if (eChange.isChanged ())
          {
            final EText eText = StringHelper.isEmpty (sNewMessage) ? EText.RESET_SUCCESS : EText.SAVE_SUCCESS;
            aWPEC.postRedirectGetInternal (success (eText.getDisplayText (aDisplayLocale)));
          }
        }
      }
      else
      {
        // Show input form
        final BootstrapForm aForm = aNodeList.addAndReturnChild (getUIHandler ().createFormSelf (aWPEC));
        aForm.setLeft (BootstrapGridSpec.builder ().lg (2).xl (1).build ());

        final var aSystemMsgData = aSystemMsgMgr.getSystemMessageData ();

        aForm.addFormGroup (new BootstrapFormGroup ().setLabel (EText.LABEL_SEVERITY.getDisplayText (aDisplayLocale))
                                                     .setCtrl (new HCSystemMessageTypeSelect (new RequestField (FIELD_SEVERITY,
                                                                                                                aSystemMsgData.getMessageType ()
                                                                                                                              .getID ()),
                                                                                              aDisplayLocale)));
        aForm.addFormGroup (new BootstrapFormGroup ().setLabel (EText.LABEL_MESSAGE.getDisplayText (aDisplayLocale))
                                                     .setCtrl (new BootstrapMarkdownEditor (new HCTextAreaAutosize (new RequestField (FIELD_MESSAGE,
                                                                                                                                      aSystemMsgData.getMessage ())),
                                                                                            AJAX_PREVIEW.getInvocationURL (aWPEC.getRequestScope ()),
                                                                                            aDisplayLocale)));
        aForm.addChild (div (BootstrapSystemMessage.getDefaultFormatter ().getDisplayText (aDisplayLocale)));
        aForm.addChild (new HCHiddenField (CPageParam.PARAM_ACTION, CPageParam.ACTION_EDIT));
        aForm.addChild (new HCHiddenField (CPageParam.PARAM_SUBACTION, CPageParam.ACTION_SAVE));
        aForm.addChild (getCSRFHandler ().createCSRFNonceField ());

        final BootstrapButtonToolbar aToolbar = aForm.addAndReturnChild (new BootstrapButtonToolbar (aWPEC));
        // Submit before cancel
        aToolbar.addSubmitButtonSave (aDisplayLocale);
        aToolbar.addButtonCancel (aDisplayLocale);
        bShowList = false;
      }
    }

    if (bShowList)
    {
      final var aSystemMsgData = aSystemMsgMgr.getSystemMessageData ();

      // Add last update datetime
      final LocalDateTime aLastUpdateDT = aSystemMsgData.getLastUpdateDT ();
      if (aLastUpdateDT != null)
      {
        aNodeList.addChild (getUIHandler ().createActionHeader (EText.LAST_UPDATE.getDisplayTextWithArgs (aDisplayLocale,
                                                                                                          PDTToString.getAsString (aLastUpdateDT,
                                                                                                                                   aDisplayLocale))));
      }

      final BootstrapForm aForm = aNodeList.addAndReturnChild (getUIHandler ().createFormSelf (aWPEC));

      if (aSystemMsgData.hasMessage ())
      {
        // Show current message
        aForm.addChild (getUIHandler ().createDataGroupHeader (EText.CURRENT_MESSAGE_TYPE.getDisplayTextWithArgs (aDisplayLocale,
                                                                                                                  aSystemMsgData.getMessageType ()
                                                                                                                                .getDisplayText (aDisplayLocale))));
        aForm.addChild (div (renderCurrentSystemMessage (aWPEC)));
      }
      else
      {
        // No message present
        aForm.addChild (info (EText.NO_SYSTEM_MESSAGE.getDisplayText (aDisplayLocale)));
      }

      aForm.addChild (new HCHiddenField (CPageParam.PARAM_ACTION, CPageParam.ACTION_EDIT));
      if (aSystemMsgData.hasMessage ())
      {
        // Required for the reset button, which saves an empty message
        aForm.addChild (new HCHiddenField (FIELD_SEVERITY, aSystemMsgData.getMessageType ().getID ()));
        aForm.addChild (new HCHiddenField (FIELD_MESSAGE, ""));
        aForm.addChild (getCSRFHandler ().createCSRFNonceField ());
      }

      final BootstrapButtonToolbar aToolbar = aForm.addAndReturnChild (new BootstrapButtonToolbar (aWPEC));
      aToolbar.addSubmitButton (EPhotonCoreText.BUTTON_EDIT.getDisplayText (aDisplayLocale), EDefaultIcon.EDIT);
      if (aSystemMsgData.hasMessage ())
      {
        // Only this button sends the sub action, so the form behaves like "edit" + "save" with an empty
        // message
        aToolbar.addAndReturnSubmitButton (EText.BUTTON_RESET.getDisplayText (aDisplayLocale),
                                           null,
                                           EDefaultIcon.DELETE)
                .setName (CPageParam.PARAM_SUBACTION)
                .setValue (CPageParam.ACTION_SAVE);
      }
    }
  }
}
