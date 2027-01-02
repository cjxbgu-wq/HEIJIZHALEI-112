package j2;

import android.content.Context;
import android.content.res.XmlResourceParser;
import android.text.TextUtils;
import java.io.IOException;

final class b {
    private static a.C0051a a(XmlResourceParser xmlResourceParser) {
        a.C0051a c0051a = new a.C0051a();
        c0051a.f4195a = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "name");
        c0051a.f4196b = xmlResourceParser.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "supportsPictureInPicture", false);
        return c0051a;
    }

    static a b(Context context, int i4) throws IOException {
        a aVar = new a();
        XmlResourceParser xmlResourceParserOpenXmlResourceParser = context.getAssets().openXmlResourceParser(i4, "AndroidManifest.xml");
        do {
            if (xmlResourceParserOpenXmlResourceParser.getEventType() == 2) {
                String name = xmlResourceParserOpenXmlResourceParser.getName();
                if (TextUtils.equals("manifest", name)) {
                    aVar.f4189a = xmlResourceParserOpenXmlResourceParser.getAttributeValue(null, "package");
                }
                if (TextUtils.equals("uses-sdk", name)) {
                    aVar.f4190b = f(xmlResourceParserOpenXmlResourceParser);
                }
                if (TextUtils.equals("uses-permission", name) || TextUtils.equals("uses-permission-sdk-23", name) || TextUtils.equals("uses-permission-sdk-m", name)) {
                    aVar.f4191c.add(d(xmlResourceParserOpenXmlResourceParser));
                }
                if (TextUtils.equals("application", name)) {
                    aVar.f4192d = c(xmlResourceParserOpenXmlResourceParser);
                }
                if (TextUtils.equals("activity", name) || TextUtils.equals("activity-alias", name)) {
                    aVar.f4193e.add(a(xmlResourceParserOpenXmlResourceParser));
                }
                if (TextUtils.equals("service", name)) {
                    aVar.f4194f.add(e(xmlResourceParserOpenXmlResourceParser));
                }
            }
        } while (xmlResourceParserOpenXmlResourceParser.next() != 1);
        xmlResourceParserOpenXmlResourceParser.close();
        return aVar;
    }

    private static pkg_a.b c(XmlResourceParser xmlResourceParser) {
        pkg_a.b bVar = new pkg_a.b();
        bVar.f4197a = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "name");
        bVar.f4198b = xmlResourceParser.getAttributeBooleanValue("http://schemas.android.com/apk/res/android", "requestLegacyExternalStorage", false);
        return bVar;
    }

    private static pkg_a.c d(XmlResourceParser xmlResourceParser) {
        pkg_a.c cVar = new pkg_a.c();
        cVar.f4199a = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "name");
        cVar.f4200b = xmlResourceParser.getAttributeIntValue("http://schemas.android.com/apk/res/android", "maxSdkVersion", Integer.MAX_VALUE);
        cVar.f4201c = xmlResourceParser.getAttributeIntValue("http://schemas.android.com/apk/res/android", "usesPermissionFlags", 0);
        return cVar;
    }

    private static pkg_a.d e(XmlResourceParser xmlResourceParser) {
        pkg_a.d dVar = new pkg_a.d();
        dVar.f4202a = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "name");
        dVar.f4203b = xmlResourceParser.getAttributeValue("http://schemas.android.com/apk/res/android", "permission");
        return dVar;
    }

    private static pkg_a.e f(XmlResourceParser xmlResourceParser) {
        pkg_a.e eVar = new pkg_a.e();
        eVar.f4204a = xmlResourceParser.getAttributeIntValue("http://schemas.android.com/apk/res/android", "minSdkVersion", 0);
        return eVar;
    }
}
