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

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import java.io.File;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.Locale;

import org.jspecify.annotations.NonNull;
import org.junit.Test;

import com.helger.base.string.StringHelper;
import com.helger.collection.commons.CommonsTreeSet;
import com.helger.collection.commons.ICommonsSortedSet;
import com.helger.photon.uicore.page.help.IWebPageHelpProvider;

/**
 * Test class for class {@link BootstrapPagesHelp}.
 *
 * @author Philip Helger
 */
public final class BootstrapPagesHelpTest
{
  private static final File HELP_DIR = new File ("src/main/resources/" + BootstrapPagesHelp.HELP_BASE_PATH);
  private static final String [] LANGUAGES = { "en", "de" };

  @NonNull
  private static ICommonsSortedSet <String> _getAllAdminPageIDs () throws IllegalAccessException
  {
    final ICommonsSortedSet <String> ret = new CommonsTreeSet <> ();
    for (final Field aField : BootstrapPagesMenuConfigurator.class.getFields ())
      if (Modifier.isStatic (aField.getModifiers ()) &&
          aField.getType () == String.class &&
          aField.getName ().startsWith ("MENU_ADMIN_"))
        ret.add ((String) aField.get (null));
    return ret;
  }

  @NonNull
  private static ICommonsSortedSet <String> _getAllHelpIDs (@NonNull final String sLanguage)
  {
    final File [] aFiles = new File (HELP_DIR, sLanguage).listFiles ( (d, n) -> n.endsWith (".md"));
    assertNotNull ("No help directory for language " + sLanguage, aFiles);
    final ICommonsSortedSet <String> ret = new CommonsTreeSet <> ();
    for (final File aFile : aFiles)
      ret.add (StringHelper.trimEnd (aFile.getName (), ".md"));
    return ret;
  }

  @Test
  public void testAllHelpFilesBelongToAdminPages () throws Exception
  {
    final ICommonsSortedSet <String> aPageIDs = _getAllAdminPageIDs ();
    assertTrue (aPageIDs.contains (BootstrapPagesMenuConfigurator.MENU_ADMIN_SECURITY_USER));
    for (final String sLanguage : LANGUAGES)
    {
      final ICommonsSortedSet <String> aHelpIDs = _getAllHelpIDs (sLanguage);
      assertFalse ("No help files for language " + sLanguage, aHelpIDs.isEmpty ());
      for (final String sHelpID : aHelpIDs)
        assertTrue ("Help file '" + sLanguage + "/" + sHelpID + ".md' does not belong to a MENU_ADMIN_* page ID",
                    aPageIDs.contains (sHelpID));
    }
  }

  @Test
  public void testAllLanguagesHaveTheSameFiles ()
  {
    final ICommonsSortedSet <String> aEnHelpIDs = _getAllHelpIDs ("en");
    for (final String sLanguage : LANGUAGES)
      assertEquals ("Different help files for language " + sLanguage, aEnHelpIDs, _getAllHelpIDs (sLanguage));
  }

  @Test
  public void testHelpProvider ()
  {
    final IWebPageHelpProvider aProvider = BootstrapPagesHelp.getHelpProvider ();
    assertNotNull (aProvider);
    for (final String sHelpID : _getAllHelpIDs ("en"))
    {
      assertNotNull (sHelpID, aProvider.getHelpContent (sHelpID, Locale.ENGLISH));
      assertNotNull (sHelpID, aProvider.getHelpContent (sHelpID, Locale.GERMAN));
      // Fallback to English
      assertNotNull (sHelpID, aProvider.getHelpContent (sHelpID, Locale.FRENCH));
    }
    assertNull (aProvider.getHelpContent ("no_such_page", Locale.ENGLISH));
  }
}
