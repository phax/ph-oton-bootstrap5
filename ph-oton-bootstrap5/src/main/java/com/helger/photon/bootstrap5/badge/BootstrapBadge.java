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
package com.helger.photon.bootstrap5.badge;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import com.helger.annotation.concurrent.NotThreadSafe;
import com.helger.html.hc.IHCConversionSettingsToNode;
import com.helger.html.hc.IHCHasChildrenMutable;
import com.helger.html.hc.IHCNode;
import com.helger.html.hc.html.textlevel.AbstractHCSpan;
import com.helger.photon.bootstrap5.CBootstrapCSS;

/**
 * Bootstrap5 badge.
 *
 * @author Philip Helger
 */
@NotThreadSafe
public class BootstrapBadge extends AbstractHCSpan <BootstrapBadge>
{
  public static final boolean DEFAULT_PILL = false;

  private EBootstrapBadgeType m_eBadgeType;
  private boolean m_bPill = DEFAULT_PILL;

  public BootstrapBadge ()
  {}

  public BootstrapBadge (@Nullable final EBootstrapBadgeType eType)
  {
    setBadgeType (eType);
  }

  @NonNull
  public EBootstrapBadgeType getBadgeType ()
  {
    return m_eBadgeType;
  }

  @NonNull
  public final BootstrapBadge setBadgeType (@Nullable final EBootstrapBadgeType eType)
  {
    m_eBadgeType = eType;
    return this;
  }

  public boolean isPill ()
  {
    return m_bPill;
  }

  @NonNull
  public final BootstrapBadge setPill (final boolean bPill)
  {
    m_bPill = bPill;
    return this;
  }

  @Override
  protected void onFinalizeNodeState (@NonNull final IHCConversionSettingsToNode aConversionSettings,
                                      @NonNull final IHCHasChildrenMutable <?, ? super IHCNode> aTargetNode)
  {
    super.onFinalizeNodeState (aConversionSettings, aTargetNode);
    addClasses (CBootstrapCSS.BADGE, m_eBadgeType);
    if (m_bPill)
      addClass (CBootstrapCSS.ROUNDED_PILL);
  }

  @Nullable
  public static BootstrapBadge createOnDemand (@Nullable final IHCNode aNode)
  {
    return aNode == null ? null : new BootstrapBadge ().addChild (aNode);
  }

  @NonNull
  public static BootstrapBadge createNumeric (final int nValue)
  {
    return new BootstrapBadge ().addChild (Integer.toString (nValue));
  }

  @NonNull
  public static BootstrapBadge createNumeric (final long nValue)
  {
    return new BootstrapBadge ().addChild (Long.toString (nValue));
  }
}
