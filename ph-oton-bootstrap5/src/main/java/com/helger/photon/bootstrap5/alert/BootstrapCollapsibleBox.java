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
package com.helger.photon.bootstrap5.alert;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import com.helger.annotation.concurrent.NotThreadSafe;
import com.helger.html.css.DefaultCSSClassProvider;
import com.helger.html.css.ICSSClassProvider;
import com.helger.html.hc.IHCNode;
import com.helger.html.hc.html.grouping.HCDiv;
import com.helger.html.hc.html.textlevel.HCSpan;
import com.helger.photon.bootstrap5.CBootstrapCSS;
import com.helger.photon.bootstrap5.button.BootstrapButton;
import com.helger.photon.bootstrap5.button.EBootstrapButtonType;
import com.helger.photon.bootstrap5.utils.BootstrapCollapseHelper;

/**
 * A Bootstrap alert box, whose body can be collapsed and expanded by clicking on its header. The
 * header shows a chevron on the right side, that points down if the body is expanded and to the
 * right if it is collapsed. The styles are part of <code>bootstrap5-ph.css</code>.
 *
 * @author Philip Helger
 * @since 1.1.0
 */
@NotThreadSafe
public class BootstrapCollapsibleBox extends AbstractBootstrapAlert <BootstrapCollapsibleBox>
{
  /** The button in the header, that toggles the body */
  public static final ICSSClassProvider CSS_CLASS_TOGGLE = DefaultCSSClassProvider.create ("ph-collapsible-box-toggle");
  /** The chevron in the header */
  public static final ICSSClassProvider CSS_CLASS_CHEVRON = DefaultCSSClassProvider.create ("ph-collapsible-box-chevron");
  /** The chevron in the header, if no custom chevron icon is used */
  public static final ICSSClassProvider CSS_CLASS_CHEVRON_DEFAULT = DefaultCSSClassProvider.create ("ph-collapsible-box-chevron-default");

  /** By default the body is collapsed */
  public static final boolean DEFAULT_EXPANDED = false;

  private final BootstrapButton m_aToggle;
  private final HCSpan m_aHeader;
  private final HCSpan m_aChevron;
  private final HCDiv m_aBody;
  private final HCDiv m_aCollapsible;
  private boolean m_bExpanded = DEFAULT_EXPANDED;

  public BootstrapCollapsibleBox (@NonNull final EBootstrapAlertType eType)
  {
    super (eType);
    m_aHeader = new HCSpan ();
    m_aChevron = new HCSpan ().addClasses (CSS_CLASS_CHEVRON, CSS_CLASS_CHEVRON_DEFAULT, CBootstrapCSS.MS_AUTO);
    m_aToggle = new BootstrapButton (EBootstrapButtonType.LINK).addClasses (CSS_CLASS_TOGGLE,
                                                                            CBootstrapCSS.P_0,
                                                                            CBootstrapCSS.W_100,
                                                                            CBootstrapCSS.D_FLEX,
                                                                            CBootstrapCSS.ALIGN_ITEMS_CENTER,
                                                                            CBootstrapCSS.TEXT_START)
                                                               .addChild (m_aHeader)
                                                               .addChild (m_aChevron);
    m_aBody = new HCDiv ().addClass (CBootstrapCSS.MT_2);
    m_aCollapsible = new HCDiv ().addChild (m_aBody);
    BootstrapCollapseHelper.makeCollapsible (m_aToggle, m_aCollapsible);
    addChild (m_aToggle);
    addChild (m_aCollapsible);
    _applyExpanded ();
  }

  private void _applyExpanded ()
  {
    if (m_bExpanded)
    {
      m_aCollapsible.addClass (CBootstrapCSS.SHOW);
      m_aToggle.removeClass (CBootstrapCSS.COLLAPSED);
    }
    else
    {
      m_aCollapsible.removeClass (CBootstrapCSS.SHOW);
      m_aToggle.addClass (CBootstrapCSS.COLLAPSED);
    }
    m_aToggle.customAttrs ().setAriaExpanded (m_bExpanded);
  }

  /**
   * @return The header element, that is shown left of the chevron. Add the header text and an
   *         optional icon to it. Never <code>null</code>.
   */
  @NonNull
  public final HCSpan getHeader ()
  {
    return m_aHeader;
  }

  /**
   * @return The body element, that can be collapsed and expanded. Add the content to it. Never
   *         <code>null</code>.
   */
  @NonNull
  public final HCDiv getBody ()
  {
    return m_aBody;
  }

  /**
   * @return <code>true</code> if the body is initially expanded, <code>false</code> if it is
   *         initially collapsed.
   */
  public final boolean isExpanded ()
  {
    return m_bExpanded;
  }

  /**
   * Set whether the body is initially expanded or collapsed.
   *
   * @param bExpanded
   *        <code>true</code> for expanded, <code>false</code> for collapsed.
   * @return this for chaining
   */
  @NonNull
  public final BootstrapCollapsibleBox setExpanded (final boolean bExpanded)
  {
    m_bExpanded = bExpanded;
    _applyExpanded ();
    return this;
  }

  /**
   * Use a custom icon as the chevron, instead of the CSS based default. The icon should point down,
   * because it is rotated if the body is collapsed.
   *
   * @param aIcon
   *        The icon to use. May be <code>null</code> to use the CSS based default.
   * @return this for chaining
   */
  @NonNull
  public final BootstrapCollapsibleBox setChevronIcon (@Nullable final IHCNode aIcon)
  {
    m_aChevron.removeAllChildren ();
    if (aIcon == null)
      m_aChevron.addClass (CSS_CLASS_CHEVRON_DEFAULT);
    else
    {
      m_aChevron.removeClass (CSS_CLASS_CHEVRON_DEFAULT);
      m_aChevron.addChild (aIcon);
    }
    return this;
  }
}
