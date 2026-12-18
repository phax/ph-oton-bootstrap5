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
package com.helger.photon.bootstrap5.pages;

import java.util.function.Predicate;
import java.util.function.Supplier;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import com.helger.annotation.concurrent.NotThreadSafe;
import com.helger.base.enforce.ValueEnforcer;
import com.helger.html.hc.IHCNode;
import com.helger.html.hc.html.textlevel.HCSpan;
import com.helger.photon.bootstrap5.CBootstrapCSS;
import com.helger.photon.bootstrap5.alert.BootstrapCollapsibleBox;
import com.helger.photon.bootstrap5.alert.EBootstrapAlertType;
import com.helger.photon.uicore.icon.EDefaultIcon;
import com.helger.photon.uicore.page.EWebPageText;
import com.helger.photon.uicore.page.IWebPageExecutionContext;
import com.helger.photon.uicore.page.help.IWebPageHelpRenderer;
import com.helger.photon.uicore.page.help.WebPageHelpSettings;

/**
 * An {@link IWebPageHelpRenderer} that shows the help of a page in a
 * {@link BootstrapCollapsibleBox}, with the header "Help on this page". Register it with
 * {@link WebPageHelpSettings#setHelpRenderer(IWebPageHelpRenderer)}.
 *
 * @author Philip Helger
 * @since 1.1.0
 */
@NotThreadSafe
public class BootstrapWebPageHelpRenderer implements IWebPageHelpRenderer
{
  public static final EBootstrapAlertType DEFAULT_ALERT_TYPE = EBootstrapAlertType.INFO;
  /** By default the help box is initially collapsed */
  public static final boolean DEFAULT_EXPANDED = false;

  private EBootstrapAlertType m_eAlertType = DEFAULT_ALERT_TYPE;
  private Predicate <IWebPageExecutionContext> m_aExpandedPredicate = x -> DEFAULT_EXPANDED;
  private Supplier <? extends IHCNode> m_aChevronIconSupplier;

  public BootstrapWebPageHelpRenderer ()
  {}

  @NonNull
  public final EBootstrapAlertType getAlertType ()
  {
    return m_eAlertType;
  }

  /**
   * @param eAlertType
   *        The alert type of the box. May not be <code>null</code>. Defaults to
   *        {@link #DEFAULT_ALERT_TYPE}.
   * @return this for chaining
   */
  @NonNull
  public final BootstrapWebPageHelpRenderer setAlertType (@NonNull final EBootstrapAlertType eAlertType)
  {
    ValueEnforcer.notNull (eAlertType, "AlertType");
    m_eAlertType = eAlertType;
    return this;
  }

  /**
   * Set the predicate that decides, whether the help box is initially expanded or collapsed, e.g.
   * based on a user or session setting.
   *
   * @param aExpandedPredicate
   *        The predicate. <code>true</code> means expanded. May not be <code>null</code>. By default
   *        the box is always collapsed (see {@link #DEFAULT_EXPANDED}).
   * @return this for chaining
   */
  @NonNull
  public final BootstrapWebPageHelpRenderer setExpandedPredicate (@NonNull final Predicate <IWebPageExecutionContext> aExpandedPredicate)
  {
    ValueEnforcer.notNull (aExpandedPredicate, "ExpandedPredicate");
    m_aExpandedPredicate = aExpandedPredicate;
    return this;
  }

  /**
   * Use a custom chevron icon.
   *
   * @param aChevronIconSupplier
   *        The supplier of the chevron icon. It is called for every help box, because a node may
   *        only be used once. May be <code>null</code> to use the CSS based default.
   * @return this for chaining
   * @see BootstrapCollapsibleBox#setChevronIcon(IHCNode)
   */
  @NonNull
  public final BootstrapWebPageHelpRenderer setChevronIcon (@Nullable final Supplier <? extends IHCNode> aChevronIconSupplier)
  {
    m_aChevronIconSupplier = aChevronIconSupplier;
    return this;
  }

  @NonNull
  public IHCNode createHelpNode (@NonNull final IWebPageExecutionContext aWPEC, @NonNull final IHCNode aHelpContent)
  {
    final BootstrapCollapsibleBox ret = new BootstrapCollapsibleBox (m_eAlertType);
    ret.getHeader ()
       .addChild (EDefaultIcon.HELP.getAsNode ())
       .addChild (new HCSpan ().addClass (CBootstrapCSS.MS_2)
                               .addChild (EWebPageText.PAGE_HELP_HEADER.getDisplayText (aWPEC.getDisplayLocale ())));
    ret.getBody ().addChild (aHelpContent);
    ret.setExpanded (m_aExpandedPredicate.test (aWPEC));
    if (m_aChevronIconSupplier != null)
      ret.setChevronIcon (m_aChevronIconSupplier.get ());
    return ret;
  }
}
