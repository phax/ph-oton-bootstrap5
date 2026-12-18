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
package com.helger.photon.bootstrap5.ext;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import com.helger.annotation.concurrent.GuardedBy;
import com.helger.annotation.concurrent.NotThreadSafe;
import com.helger.base.concurrent.SimpleReadWriteLock;
import com.helger.base.enforce.ValueEnforcer;
import com.helger.base.string.StringHelper;
import com.helger.photon.bootstrap5.alert.AbstractBootstrapAlert;
import com.helger.photon.bootstrap5.alert.EBootstrapAlertType;
import com.helger.photon.core.systemmsg.ISystemMessageRenderer;
import com.helger.photon.mgrs.PhotonBasicManager;
import com.helger.photon.mgrs.sysmsg.ESystemMessageType;
import com.helger.photon.mgrs.sysmsg.ISystemMessageManager;
import com.helger.photon.uicore.systemmsg.SystemMessageRendererMarkdown;
import com.helger.photon.uicore.systemmsg.SystemMessageRendererPlainText;

/**
 * Render the system message using a Bootstrap alert window.
 *
 * @author Philip Helger
 */
@NotThreadSafe
public class BootstrapSystemMessage extends AbstractBootstrapAlert <BootstrapSystemMessage>
{
  public static final ISystemMessageRenderer FORMATTER_DEFAULT = SystemMessageRendererPlainText.INSTANCE;

  private static final SimpleReadWriteLock RW_LOCK = new SimpleReadWriteLock ();
  @GuardedBy ("RW_LOCK")
  private static ISystemMessageRenderer s_aFormatter = FORMATTER_DEFAULT;

  @NonNull
  public static ISystemMessageRenderer getDefaultFormatter ()
  {
    return RW_LOCK.readLockedGet (() -> s_aFormatter);
  }

  /**
   * Set the default text formatter to be used. This can e.g. be used to easily visualize Markdown
   * syntax in the system message.
   *
   * @param aFormatter
   *        The formatter callback. May not be <code>null</code>.
   */
  public static void setDefaultFormatter (@NonNull final ISystemMessageRenderer aFormatter)
  {
    ValueEnforcer.notNull (aFormatter, "Formatter");
    RW_LOCK.writeLocked (() -> s_aFormatter = aFormatter);
  }

  public static boolean isDefaultMarkdown ()
  {
    return getDefaultFormatter () instanceof SystemMessageRendererMarkdown;
  }

  /**
   * Set a default formatter that interprets the system message as Markdown.
   *
   * @param bUseMarkdown
   *        <code>true</code> to use MD <code>false</code> to use the default formatter.
   */
  public static void setDefaultUseMarkdown (final boolean bUseMarkdown)
  {
    setDefaultFormatter (bUseMarkdown ? SystemMessageRendererMarkdown.INSTANCE
                                      : SystemMessageRendererPlainText.INSTANCE);
  }

  @NonNull
  public static EBootstrapAlertType getAlertType (@NonNull final ESystemMessageType eSystemMessageType)
  {
    // Create empty boxes
    return switch (eSystemMessageType)
    {
      case INFO -> EBootstrapAlertType.INFO;
      case WARNING -> EBootstrapAlertType.WARNING;
      case ERROR -> EBootstrapAlertType.DANGER;
      case SUCCESS -> EBootstrapAlertType.SUCCESS;
      default -> throw new IllegalArgumentException ("Illegal message type: " + eSystemMessageType);
    };
  }

  protected BootstrapSystemMessage (@NonNull final ESystemMessageType eSystemMessageType)
  {
    super (getAlertType (eSystemMessageType));
  }

  @NonNull
  public BootstrapSystemMessage setSystemMessage (@Nullable final String sContent)
  {
    removeAllChildren ();
    if (StringHelper.isNotEmpty (sContent))
      getDefaultFormatter ().renderSystemMessage (sContent, this);
    return this;
  }

  @Nullable
  public static BootstrapSystemMessage createDefault ()
  {
    final ISystemMessageManager aSystemMsgMgr = PhotonBasicManager.getSystemMessageMgr ();
    final var aSystemMsgData = aSystemMsgMgr.getSystemMessageData ();
    return create (aSystemMsgData.getMessageType (), aSystemMsgData.getMessage ());
  }

  @Nullable
  public static BootstrapSystemMessage create (@NonNull final ESystemMessageType eSystemMessageType,
                                               @Nullable final String sSystemMessage)
  {
    if (StringHelper.isEmpty (sSystemMessage))
      return null;

    return new BootstrapSystemMessage (eSystemMessageType).setSystemMessage (sSystemMessage);
  }
}
