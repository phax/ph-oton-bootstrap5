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
package com.helger.photon.bootstrap5.pages.sysinfo;

import java.io.File;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStore.TrustedCertificateEntry;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.time.LocalDateTime;
import java.util.Locale;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import com.helger.annotation.Nonempty;
import com.helger.annotation.concurrent.NotThreadSafe;
import com.helger.annotation.misc.Translatable;
import com.helger.base.compare.ESortOrder;
import com.helger.base.lang.clazz.ClassHelper;
import com.helger.base.string.StringHelper;
import com.helger.base.system.SystemProperties;
import com.helger.collection.commons.CommonsArrayList;
import com.helger.collection.commons.ICommonsList;
import com.helger.datetime.format.PDTToString;
import com.helger.datetime.helper.PDTFactory;
import com.helger.html.hc.html.IHCElementWithChildren;
import com.helger.html.hc.html.grouping.HCOL;
import com.helger.html.hc.html.grouping.IHCLI;
import com.helger.html.hc.html.tabular.HCRow;
import com.helger.html.hc.html.tabular.HCTable;
import com.helger.html.hc.impl.HCNodeList;
import com.helger.photon.bootstrap5.pages.AbstractBootstrapWebPage;
import com.helger.photon.bootstrap5.pages.BootstrapPagesMenuConfigurator;
import com.helger.photon.bootstrap5.uictrls.datatables.BootstrapDataTables;
import com.helger.photon.bootstrap5.uictrls.ext.BootstrapTechnicalUI;
import com.helger.photon.core.EPhotonCoreText;
import com.helger.photon.uicore.page.EWebPageText;
import com.helger.photon.uicore.page.IWebPageExecutionContext;
import com.helger.photon.uictrls.datatables.column.DTCol;
import com.helger.photon.uictrls.datatables.column.EDTColType;
import com.helger.security.keystore.EKeyStoreType;
import com.helger.security.keystore.KeyStoreHelper;
import com.helger.security.keystore.LoadedKeyStore;
import com.helger.text.IMultilingualText;
import com.helger.text.display.IHasDisplayTextWithArgs;
import com.helger.text.resolve.DefaultTextResolver;
import com.helger.text.util.TextHelper;

/**
 * Page showing "cacerts" file
 *
 * @author Philip Helger
 * @param <WPECTYPE>
 *        Web Page Execution Context type
 */
@NotThreadSafe
public class BasePageSysInfoCACerts <WPECTYPE extends IWebPageExecutionContext> extends
                                    AbstractBootstrapWebPage <WPECTYPE>
{
  @Translatable
  protected enum EText implements IHasDisplayTextWithArgs
  {
    MSG_ALIAS ("Alias", "Alias"),
    MSG_SUBJECT ("Subject", "Subject"),
    MSG_ROOT_CERT ("Root-Zertifikat?", "Root cert?"),
    MSG_VALID_FROM ("Gültig ab", "Valid from"),
    MSG_VALID_TO ("Gültig bis", "Valid to"),
    MSG_NOT_X509 ("Kein X509-Zertifikat", "Not an X509 certificate"),
    MSG_UNSUPPORTED_TYPE ("Nicht unterstützter Typ: {0}", "Unsupported type: {0}"),
    MSG_PASSWORD_REQUIRED ("Passwort erforderlich?", "Password required?"),
    MSG_ERROR_TRAVERSING ("Fehler beim Durchlaufen des Trust Stores.", "Error traversing trust store."),
    MSG_CHECKING_FILE ("Prüfe Datei ", "Checking file "),
    MSG_ERROR_LOADING ("Fehler beim Laden des Key Stores - {0}", "Failed to load the keystore - {0}"),
    MSG_FILE_NOT_READABLE ("Die Datei existiert, kann aber nicht gelesen werden", "File exists but cannot be read"),
    MSG_FILE_NOT_EXISTING ("Die Datei existiert nicht", "File does not exist");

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

  public BasePageSysInfoCACerts (@NonNull @Nonempty final String sID)
  {
    super (sID, EWebPageText.PAGE_NAME_SYSINFO_CACERTS.getAsMLT ());
  }

  public BasePageSysInfoCACerts (@NonNull @Nonempty final String sID, @NonNull final String sName)
  {
    super (sID, sName);
  }

  public BasePageSysInfoCACerts (@NonNull @Nonempty final String sID,
                                 @NonNull final String sName,
                                 @Nullable final String sDescription)
  {
    super (sID, sName, sDescription);
  }

  public BasePageSysInfoCACerts (@NonNull @Nonempty final String sID,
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
    return BootstrapPagesMenuConfigurator.MENU_ADMIN_SYSINFO_CACERTS;
  }

  private void _showKeyStore (@NonNull final WPECTYPE aWPEC,
                              final int nFileIndex,
                              @NonNull final IHCElementWithChildren <?> aTarget,
                              @NonNull final KeyStore aKS)
  {
    final Locale aDisplayLocale = aWPEC.getDisplayLocale ();

    try
    {
      final ICommonsList <String> aAliases = new CommonsArrayList <> (aKS.aliases ());
      final HCTable aTable = new HCTable (new DTCol (EText.MSG_ALIAS.getDisplayText (aDisplayLocale)),
                                          new DTCol (EText.MSG_SUBJECT.getDisplayText (aDisplayLocale)).setInitialSorting (ESortOrder.ASCENDING),
                                          new DTCol (EText.MSG_ROOT_CERT.getDisplayText (aDisplayLocale)),
                                          new DTCol (EText.MSG_VALID_FROM.getDisplayText (aDisplayLocale)).setWidth (170)
                                                                  .setDisplayType (EDTColType.DATETIME, aDisplayLocale),
                                          new DTCol (EText.MSG_VALID_TO.getDisplayText (aDisplayLocale)).setWidth (170)
                                                                .setDisplayType (EDTColType.DATETIME, aDisplayLocale))
                                                                                                                      .setID (getID () +
                                                                                                                              nFileIndex);
      for (final String sAlias : aAliases)
      {
        final HCRow aRow = aTable.addBodyRow ();
        aRow.addCell (sAlias);
        try
        {
          final KeyStore.Entry aEntry = aKS.getEntry (sAlias, null);
          if (aEntry instanceof KeyStore.TrustedCertificateEntry)
          {
            final KeyStore.TrustedCertificateEntry aTCEntry = (TrustedCertificateEntry) aEntry;
            final Certificate aCert = aTCEntry.getTrustedCertificate ();
            if (aCert instanceof X509Certificate)
            {
              final X509Certificate aX509Cert = (X509Certificate) aCert;
              final String sSubject = aX509Cert.getSubjectX500Principal ().getName ();
              final String sIssuer = aX509Cert.getIssuerX500Principal ().getName ();
              final boolean bIsRoot = sSubject.equals (sIssuer);
              aRow.addCell (sSubject);
              // Show the issuer only if it is not root
              aRow.addCell (EPhotonCoreText.getYesOrNo (bIsRoot, aDisplayLocale), bIsRoot ? null : sIssuer);
              final LocalDateTime aNotBefore = PDTFactory.createLocalDateTime (aX509Cert.getNotBefore ());
              aRow.addCell (PDTToString.getAsString (aNotBefore, aDisplayLocale));
              final LocalDateTime aNotAfter = PDTFactory.createLocalDateTime (aX509Cert.getNotAfter ());
              aRow.addCell (PDTToString.getAsString (aNotAfter, aDisplayLocale));
            }
            else
            {
              aRow.addCell (em (EText.MSG_NOT_X509.getDisplayText (aDisplayLocale)));
              aRow.addCell ();
              aRow.addCell ();
              aRow.addCell ();
            }
          }
          else
          {
            aRow.addCell (em (EText.MSG_UNSUPPORTED_TYPE.getDisplayTextWithArgs (aDisplayLocale,
                                                                       ClassHelper.getClassLocalName (aEntry))));
            aRow.addCell ();
            aRow.addCell ();
            aRow.addCell ();
          }
        }
        catch (final GeneralSecurityException ex)
        {
          aRow.addCell (em (EText.MSG_PASSWORD_REQUIRED.getDisplayText (aDisplayLocale)));
          aRow.addCell ();
          aRow.addCell ();
          aRow.addCell ();
        }
      }
      aTarget.addChild (aTable).addChild (BootstrapDataTables.createDefaultDataTables (aWPEC, aTable));
    }
    catch (final GeneralSecurityException ex)
    {
      aTarget.addChild (error (div (EText.MSG_ERROR_TRAVERSING.getDisplayText (aDisplayLocale))).addChild (BootstrapTechnicalUI.getTechnicalDetailsNode (ex,
                                                                                                                              aDisplayLocale)));
    }
  }

  @Override
  protected void fillContent (@NonNull final WPECTYPE aWPEC)
  {
    final HCNodeList aNodeList = aWPEC.getNodeList ();
    final Locale aDisplayLocale = aWPEC.getDisplayLocale ();

    final ICommonsList <String> aPossiblePaths = new CommonsArrayList <> ();
    aPossiblePaths.add (SystemProperties.getPropertyValueOrNull ("javax.net.ssl.trustStore"));
    aPossiblePaths.add (SystemProperties.getJavaHome () + "/lib/security/cacerts");
    aPossiblePaths.add (SystemProperties.getJavaHome () + "/jre/lib/security/cacerts");

    final HCOL aOL = new HCOL ();
    int nFileIndex = 0;
    for (final String sPath : aPossiblePaths)
      if (StringHelper.isNotEmpty (sPath))
      {
        final File aFile = new File (sPath);
        final IHCLI <?> aLI = aOL.addAndReturnItem (div (EText.MSG_CHECKING_FILE.getDisplayText (aDisplayLocale)).addChild (code (aFile.getAbsolutePath ())));
        if (aFile.exists ())
        {
          if (aFile.canRead ())
          {
            final LoadedKeyStore aLKS = KeyStoreHelper.loadKeyStore (EKeyStoreType.JKS,
                                                                     sPath,
                                                                     "changeit".toCharArray ());
            if (aLKS.isSuccess ())
            {
              final KeyStore aKS = aLKS.getKeyStore ();
              _showKeyStore (aWPEC, nFileIndex, aLI, aKS);
            }
            else
              aLI.addChild (error (EText.MSG_ERROR_LOADING.getDisplayTextWithArgs (aDisplayLocale,
                                                                                       aLKS.getErrorText (aDisplayLocale))));
          }
          else
            aLI.addChild (error (EText.MSG_FILE_NOT_READABLE.getDisplayText (aDisplayLocale)));
        }
        else
          aLI.addChild (badgeWarn (EText.MSG_FILE_NOT_EXISTING.getDisplayText (aDisplayLocale)));
        ++nFileIndex;
      }
    aNodeList.addChild (aOL);
  }
}
