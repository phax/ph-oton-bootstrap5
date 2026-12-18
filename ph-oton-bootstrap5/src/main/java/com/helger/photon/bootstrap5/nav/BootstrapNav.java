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
package com.helger.photon.bootstrap5.nav;

import org.jspecify.annotations.NonNull;

import com.helger.annotation.concurrent.NotThreadSafe;
import com.helger.base.enforce.ValueEnforcer;
import com.helger.html.hc.IHCConversionSettingsToNode;
import com.helger.html.hc.IHCHasChildrenMutable;
import com.helger.html.hc.IHCNode;
import com.helger.html.hc.html.grouping.AbstractHCULBase;
import com.helger.photon.bootstrap5.CBootstrapCSS;

/**
 * Bootstrap 5 nav
 *
 * @author Philip Helger
 */
@NotThreadSafe
public class BootstrapNav extends AbstractHCULBase <BootstrapNav, BootstrapNavItem>
{
  public static final boolean DEFAULT_FILL = false;
  public static final boolean DEFAULT_JUSTIFY = false;

  private EBootstrapNavType m_eNavType;
  private boolean m_bFill = DEFAULT_FILL;
  private boolean m_bJustified = DEFAULT_JUSTIFY;

  public BootstrapNav ()
  {
    this (EBootstrapNavType.DEFAULT);
  }

  public BootstrapNav (@NonNull final EBootstrapNavType eNavType)
  {
    super (BootstrapNavItem.class);
    setType (eNavType);
  }

  @Override
  protected final BootstrapNavItem createEmptyItem ()
  {
    return new BootstrapNavItem ();
  }

  @NonNull
  public final EBootstrapNavType getNavType ()
  {
    return m_eNavType;
  }

  @NonNull
  public final BootstrapNav setType (@NonNull final EBootstrapNavType eNavType)
  {
    ValueEnforcer.notNull (eNavType, "NavType");
    m_eNavType = eNavType;
    return this;
  }

  public final boolean isFill ()
  {
    return m_bFill;
  }

  @NonNull
  public final BootstrapNav setFill (final boolean bFill)
  {
    m_bFill = bFill;
    return this;
  }

  public final boolean isJustified ()
  {
    return m_bJustified;
  }

  @NonNull
  public final BootstrapNav setJustified (final boolean bJustified)
  {
    m_bJustified = bJustified;
    return this;
  }

  @Override
  protected void onFinalizeNodeState (@NonNull final IHCConversionSettingsToNode aConversionSettings,
                                      @NonNull final IHCHasChildrenMutable <?, ? super IHCNode> aTargetNode)
  {
    super.onFinalizeNodeState (aConversionSettings, aTargetNode);
    addClass (CBootstrapCSS.NAV);
    addClass (m_eNavType.getCSSClass ());
    if (m_bFill)
      addClass (CBootstrapCSS.NAV_FILL);
    if (m_bJustified)
      addClass (CBootstrapCSS.NAV_JUSTIFIED);
  }
}
