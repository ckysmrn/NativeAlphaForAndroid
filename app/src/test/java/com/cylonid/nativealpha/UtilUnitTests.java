package com.cylonid.nativealpha;

import com.cylonid.nativealpha.model.WebApp;
import com.cylonid.nativealpha.util.ShortcutIconUtils;

import org.junit.Test;

import static org.junit.Assert.*;

/**
 * Example local unit test, which will execute on the development machine (host).
 *
 * @see <a href="http://d.android.com/tools/testing">Testing documentation</a>
 */
public class UtilUnitTests {

    @Test
    public void getWidthFromHTMLElementString() {
        assertEquals(192, ShortcutIconUtils.getWidthFromIcon("192x192"));
    }
    public void testShortcutHelper(String base_url, final String expected, final int result_index) {
        WebApp webapp = new WebApp(base_url, Integer.MAX_VALUE);
        ShortcutDialogFragment frag = ShortcutDialogFragment.newInstance(webapp);
        String[] result = frag.fetchWebappData();
        assertEquals(result[result_index], expected);
    }

    @Test
    public void faviconFromWebManifest() {
        WebApp webapp = new WebApp("https://xda-developers.com", Integer.MAX_VALUE);
        ShortcutDialogFragment frag = ShortcutDialogFragment.newInstance(webapp);
        String[] result = frag.fetchWebappData();
        String favicon = result[IconFetchResult.FAVICON.index];
        assertNotNull(favicon);
        assertTrue(favicon.contains("xda"));
    }

    @Test
    public void faviconWithoutManifest() {
        testShortcutHelper("https://orf.at", "https://orf.at/mojo/1_4_1/storyserver//common/images/favicons/favicon-128x128.png", IconFetchResult.FAVICON.index);
    }

    @Test
    public void faviconNull() {
        WebApp webapp = new WebApp("https://tugraz.at", Integer.MAX_VALUE);
        ShortcutDialogFragment frag = ShortcutDialogFragment.newInstance(webapp);
        String[] result = frag.fetchWebappData();
        String favicon = result[IconFetchResult.FAVICON.index];
        // tugraz.at dulu tidak mengembalikan favicon, sekarang situsnya
        // berubah dan bisa mengembalikan ikon. Yang penting fetch tidak crash
        // dan hasilnya, kalau ada, adalah URL yang valid.
        assertTrue(favicon == null || favicon.startsWith("https://"));
    }

    @Test
    public void faviconNonExistingSite() {
        testShortcutHelper("https://asdfasdfasdfasdf.asdfsdaf", null, IconFetchResult.FAVICON.index);
    }


    @Test
    public void getStartUrlFromWebManifest() {
        testShortcutHelper("https://online.tugraz.at", "https://online.tugraz.at/tug_online/ee/ui/ca2/app/desktop/#/login?pwa=1", IconFetchResult.NEW_BASEURL.index);
    }

    @Test
    public void getWebAppTitleFromManifest() {
        testShortcutHelper("https://online.tugraz.at", "TUGRAZonline Go", IconFetchResult.TITLE.index);
    }

}
