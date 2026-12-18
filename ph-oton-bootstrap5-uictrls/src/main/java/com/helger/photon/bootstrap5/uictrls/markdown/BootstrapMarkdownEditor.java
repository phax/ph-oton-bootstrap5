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

import java.util.Locale;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import com.helger.annotation.concurrent.NotThreadSafe;
import com.helger.annotation.misc.Translatable;
import com.helger.base.enforce.ValueEnforcer;
import com.helger.html.EHTMLRole;
import com.helger.html.hc.IHCConversionSettingsToNode;
import com.helger.html.hc.IHCHasChildrenMutable;
import com.helger.html.hc.IHCNode;
import com.helger.html.hc.html.forms.IHCTextArea;
import com.helger.html.hc.html.grouping.HCDiv;
import com.helger.html.hc.html.script.HCScriptInline;
import com.helger.html.jscode.JSExpr;
import com.helger.html.jscode.JSInvocation;
import com.helger.html.jscode.JSPackage;
import com.helger.photon.app.html.PhotonJS;
import com.helger.photon.bootstrap5.CBootstrapCSS;
import com.helger.photon.bootstrap5.base.AbstractBootstrapDiv;
import com.helger.photon.bootstrap5.nav.BootstrapNav;
import com.helger.photon.bootstrap5.nav.BootstrapNavLink;
import com.helger.photon.bootstrap5.nav.EBootstrapNavType;
import com.helger.photon.bootstrap5.uictrls.EBootstrapUICtrlsJSPathProvider;
import com.helger.text.IMultilingualText;
import com.helger.text.display.IHasDisplayText;
import com.helger.text.resolve.DefaultTextResolver;
import com.helger.text.util.TextHelper;
import com.helger.url.ISimpleURL;
import com.helger.url.SimpleURL;

/**
 * A text area for Markdown (or any other server-side formatted) text, with a "Write" and a
 * "Preview" tab. Whenever the "Preview" tab is shown, all string values of the form enclosing the
 * text area (or only the text area itself if there is no form) are POSTed as
 * <code>application/x-www-form-urlencoded</code> to the preview URL. The returned HTML fragment is
 * shown in the preview pane. Nothing is stored - the preview URL is responsible to only render the
 * text, e.g. with an AJAX function that uses
 * <code>PhotonUnifiedResponse.htmlSimple (IHCNode)</code>.<br>
 * The generated JS is vanilla JS (no jQuery).
 *
 * @author Philip Helger
 * @since 1.0.6
 */
@NotThreadSafe
public class BootstrapMarkdownEditor extends AbstractBootstrapDiv <BootstrapMarkdownEditor>
{
  @Translatable
  protected enum EText implements IHasDisplayText
  {
    TAB_WRITE ("Bearbeiten", "Write"),
    TAB_PREVIEW ("Vorschau", "Preview"),
    PREVIEW_LOADING ("Die Vorschau wird erstellt...", "Creating the preview..."),
    PREVIEW_EMPTY ("Es gibt nichts für die Vorschau.", "There is nothing to preview."),
    PREVIEW_ERROR ("Die Vorschau konnte nicht erstellt werden.", "The preview could not be created.");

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

  private final IHCTextArea <?> m_aTextArea;
  private final ISimpleURL m_aPreviewURL;
  private final BootstrapNavLink m_aWriteLink;
  private final BootstrapNavLink m_aPreviewLink;
  private final HCDiv m_aPreviewPane;
  private String m_sWriteLabel;
  private String m_sPreviewLabel;
  private String m_sPreviewLoadingText;
  private String m_sPreviewEmptyText;
  private String m_sPreviewErrorText;

  @NonNull
  private static BootstrapNavLink _createTabLink (@NonNull final BootstrapNav aNav,
                                                  @NonNull final HCDiv aPane,
                                                  final boolean bActive)
  {
    final BootstrapNavLink aLink = aNav.addItem ().addNavLink (new SimpleURL ("#" + aPane.getID ()));
    aLink.ensureID ().setActive (bActive).setRole (EHTMLRole.TAB);
    aLink.customAttrs ().setDataAttr ("bs-toggle", "tab");
    aLink.customAttrs ().setAriaControls (aPane.getID ());
    aPane.customAttrs ().setAriaLabeledBy (aLink);
    return aLink;
  }

  /**
   * Constructor
   *
   * @param aTextArea
   *        The text area containing the text to be edited. It must have a name, because it is
   *        passed to the preview URL as a request parameter. May not be <code>null</code>.
   * @param aPreviewURL
   *        The URL to be POSTed to, to retrieve the HTML preview. May not be <code>null</code>.
   * @param aDisplayLocale
   *        The display locale for the default texts. May not be <code>null</code>.
   */
  public BootstrapMarkdownEditor (@NonNull final IHCTextArea <?> aTextArea,
                                  @NonNull final ISimpleURL aPreviewURL,
                                  @NonNull final Locale aDisplayLocale)
  {
    ValueEnforcer.notNull (aTextArea, "TextArea");
    ValueEnforcer.notNull (aPreviewURL, "PreviewURL");
    ValueEnforcer.notNull (aDisplayLocale, "DisplayLocale");
    m_aTextArea = aTextArea;
    m_aPreviewURL = aPreviewURL;
    m_sWriteLabel = EText.TAB_WRITE.getDisplayText (aDisplayLocale);
    m_sPreviewLabel = EText.TAB_PREVIEW.getDisplayText (aDisplayLocale);
    m_sPreviewLoadingText = EText.PREVIEW_LOADING.getDisplayText (aDisplayLocale);
    m_sPreviewEmptyText = EText.PREVIEW_EMPTY.getDisplayText (aDisplayLocale);
    m_sPreviewErrorText = EText.PREVIEW_ERROR.getDisplayText (aDisplayLocale);

    // Build the structure here, so that the text area is found by form groups etc.
    ensureID ();
    aTextArea.ensureID ();

    final HCDiv aWritePane = new HCDiv ().ensureID ()
                                         .addClass (CBootstrapCSS.TAB_PANE)
                                         .addClass (CBootstrapCSS.ACTIVE)
                                         .setRole (EHTMLRole.TABPANEL)
                                         .addChild (aTextArea);
    m_aPreviewPane = new HCDiv ().ensureID ().addClass (CBootstrapCSS.TAB_PANE).setRole (EHTMLRole.TABPANEL);

    final BootstrapNav aNav = new BootstrapNav (EBootstrapNavType.TABS);
    aNav.setRole (EHTMLRole.TABLIST);
    m_aWriteLink = _createTabLink (aNav, aWritePane, true);
    m_aPreviewLink = _createTabLink (aNav, m_aPreviewPane, false);

    addChild (aNav);
    addChild (new HCDiv ().addClass (CBootstrapCSS.TAB_CONTENT)
                          .addClass (CBootstrapCSS.PT_2)
                          .addChild (aWritePane)
                          .addChild (m_aPreviewPane));
  }

  @NonNull
  public final IHCTextArea <?> getTextArea ()
  {
    return m_aTextArea;
  }

  @NonNull
  public final ISimpleURL getPreviewURL ()
  {
    return m_aPreviewURL;
  }

  @Nullable
  public final String getWriteLabel ()
  {
    return m_sWriteLabel;
  }

  @NonNull
  public final BootstrapMarkdownEditor setWriteLabel (@Nullable final String sWriteLabel)
  {
    m_sWriteLabel = sWriteLabel;
    return this;
  }

  @Nullable
  public final String getPreviewLabel ()
  {
    return m_sPreviewLabel;
  }

  @NonNull
  public final BootstrapMarkdownEditor setPreviewLabel (@Nullable final String sPreviewLabel)
  {
    m_sPreviewLabel = sPreviewLabel;
    return this;
  }

  @Nullable
  public final String getPreviewLoadingText ()
  {
    return m_sPreviewLoadingText;
  }

  @NonNull
  public final BootstrapMarkdownEditor setPreviewLoadingText (@Nullable final String sPreviewLoadingText)
  {
    m_sPreviewLoadingText = sPreviewLoadingText;
    return this;
  }

  @Nullable
  public final String getPreviewEmptyText ()
  {
    return m_sPreviewEmptyText;
  }

  @NonNull
  public final BootstrapMarkdownEditor setPreviewEmptyText (@Nullable final String sPreviewEmptyText)
  {
    m_sPreviewEmptyText = sPreviewEmptyText;
    return this;
  }

  @Nullable
  public final String getPreviewErrorText ()
  {
    return m_sPreviewErrorText;
  }

  @NonNull
  public final BootstrapMarkdownEditor setPreviewErrorText (@Nullable final String sPreviewErrorText)
  {
    m_sPreviewErrorText = sPreviewErrorText;
    return this;
  }

  /**
   * @return The JS invocation that refreshes the preview of this editor explicitly.
   */
  @NonNull
  public JSInvocation jsPreview ()
  {
    return JSExpr.ref ("phBootstrapMarkdownEditor").invoke ("preview").arg (getID ());
  }

  @Override
  protected void onFinalizeNodeState (@NonNull final IHCConversionSettingsToNode aConversionSettings,
                                      @NonNull final IHCHasChildrenMutable <?, ? super IHCNode> aTargetNode)
  {
    super.onFinalizeNodeState (aConversionSettings, aTargetNode);
    m_aWriteLink.addChild (m_sWriteLabel);
    m_aPreviewLink.addChild (m_sPreviewLabel);

    // All information required by the JS is stored as data attributes
    customAttrs ().setDataAttr ("ph-md-preview-url", m_aPreviewURL.getAsString ());
    customAttrs ().setDataAttr ("ph-md-textarea", m_aTextArea.getID ());
    customAttrs ().setDataAttr ("ph-md-preview", m_aPreviewPane.getID ());
    customAttrs ().setDataAttr ("ph-md-preview-tab", m_aPreviewLink.getID ());
    customAttrs ().setDataAttr ("ph-md-loading-text", m_sPreviewLoadingText);
    customAttrs ().setDataAttr ("ph-md-empty-text", m_sPreviewEmptyText);
    customAttrs ().setDataAttr ("ph-md-error-text", m_sPreviewErrorText);

    final JSPackage aPkg = new JSPackage ();
    aPkg.add (JSExpr.ref ("phBootstrapMarkdownEditor").invoke ("init").arg (getID ()));
    aTargetNode.addChild (new HCScriptInline (aPkg));
  }

  @Override
  protected void onRegisterExternalResources (@NonNull final IHCConversionSettingsToNode aConversionSettings,
                                              final boolean bForceRegistration)
  {
    super.onRegisterExternalResources (aConversionSettings, bForceRegistration);
    PhotonJS.registerJSIncludeForThisRequest (EBootstrapUICtrlsJSPathProvider.MARKDOWN_EDITOR);
  }
}
