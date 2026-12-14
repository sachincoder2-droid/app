package defpackage;

import android.content.Context;
import android.webkit.MimeTypeMap;
import android.webkit.WebResourceResponse;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.util.Collections;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: Ra2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1772Ra2 {
    public static final Map a = Collections.singletonMap("Cache-Control", "no-store");

    public static WebResourceResponse a(int i, String str) {
        return new WebResourceResponse("text/html", "utf-8", i, i == 404 ? "Not Found" : "Error", a, new ByteArrayInputStream(AbstractC6079mb1.e("<!doctype html><meta name=viewport content='width=device-width,initial-scale=1'><body style='font-family:sans-serif;padding:24px'><p>", AbstractC8011tn2.r(AbstractC8011tn2.r(AbstractC8011tn2.r(str, "&", "&amp;", false), "<", "&lt;", false), ">", "&gt;", false), "</p></body>").getBytes(SD.a)));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:68:0x0189  */
    /* JADX WARN: Code duplicated, block: B:69:0x018c  */
    public static WebResourceResponse b(Context context, C1668Qa2 c1668Qa2) {
        String str;
        Object next;
        C4410gM c4410gM = new C4410gM(context);
        Iterator it = c4410gM.k().iterator();
        do {
            boolean zHasNext = it.hasNext();
            str = c1668Qa2.a;
            if (!zHasNext) {
                next = null;
                break;
            }
            next = it.next();
        } while (!AbstractC2894ag3.b(((C3064bK) next).a, str));
        C3064bK c3064bK = (C3064bK) next;
        if (c3064bK == null) {
            return a(404, "Ye website Maya ke projects me nahi mili: " + str);
        }
        String str2 = c3064bK.a;
        File fileD = c4410gM.d(str2);
        String strE = c1668Qa2.b;
        int length = strE.length();
        String str3 = c3064bK.b;
        if (length == 0) {
            strE = c3064bK.e;
            if (!(!AbstractC8011tn2.o(strE)) || !new File(fileD, strE).isFile()) {
                strE = null;
            }
            if (strE == null) {
                Set set = XJ.a;
                strE = XJ.e(C4410gM.h(c4410gM, str2));
                if (strE == null) {
                    return a(404, "'" + str3 + "' me koi page (index.html) nahi hai.");
                }
            }
        }
        File file = new File(fileD, strE);
        if (!AbstractC8011tn2.u(file.getCanonicalFile().getPath(), AbstractC3708dj.j(fileD.getCanonicalFile().getPath(), File.separator), false)) {
            return a(404, "Ye file project ke bahar hai.");
        }
        if (file.isDirectory()) {
            file = new File(file, "index.html");
        }
        if (!file.isFile()) {
            return a(404, "'" + str3 + "' me ye file nahi hai: " + strE);
        }
        Set set2 = XJ.a;
        if (XJ.b(file.getName())) {
            LQ1 lq1 = C0387Ds0.a;
            return new WebResourceResponse("text/html", "utf-8", 200, "OK", a, new ByteArrayInputStream(C0387Ds0.c(AbstractC3946ed0.m(file), c4410gM.s(str2)).getBytes(SD.a)));
        }
        String lowerCase = AbstractC5868ln2.j0(file.getName(), '.', "").toLowerCase(Locale.ROOT);
        String mimeTypeFromExtension = MimeTypeMap.getSingleton().getMimeTypeFromExtension(lowerCase);
        if (mimeTypeFromExtension == null) {
            switch (lowerCase) {
                case "js":
                    mimeTypeFromExtension = "text/javascript";
                    break;
                case "css":
                    mimeTypeFromExtension = "text/css";
                    break;
                case "mjs":
                    mimeTypeFromExtension = "text/javascript";
                    break;
                case "svg":
                    mimeTypeFromExtension = "image/svg+xml";
                    break;
                case "json":
                    mimeTypeFromExtension = "application/json";
                    break;
                case "webmanifest":
                    mimeTypeFromExtension = "application/manifest+json";
                    break;
                default:
                    mimeTypeFromExtension = "application/octet-stream";
                    break;
            }
        }
        String str4 = mimeTypeFromExtension;
        return new WebResourceResponse(str4, (AbstractC8011tn2.u(str4, "text/", false) || AbstractC8011tn2.l(str4, "javascript", false) || AbstractC8011tn2.l(str4, "json", false)) ? "utf-8" : null, 200, "OK", a, new FileInputStream(file));
    }
}
