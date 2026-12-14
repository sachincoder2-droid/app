package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.util.TypedValue;
import java.io.IOException;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: renamed from: vU1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8461vU1 {
    public static final ThreadLocal a = new ThreadLocal();
    public static final WeakHashMap b = new WeakHashMap(0);
    public static final Object c = new Object();

    public static Typeface a(Context context, int i) {
        if (context.isRestricted()) {
            return null;
        }
        return b(context, i, new TypedValue(), 0, null, false);
    }

    public static Typeface b(Context context, int i, TypedValue typedValue, int i2, Cg3 cg3, boolean z) {
        Resources resources = context.getResources();
        resources.getValue(i, typedValue, true);
        CharSequence charSequence = typedValue.string;
        if (charSequence == null) {
            throw new Resources.NotFoundException("Resource \"" + resources.getResourceName(i) + "\" (" + Integer.toHexString(i) + ") is not a Font: " + typedValue);
        }
        String string = charSequence.toString();
        Typeface typefaceA = null;
        if (string.startsWith("res/")) {
            int i3 = typedValue.assetCookie;
            C4020eu0 c4020eu0 = AbstractC3051bG2.b;
            Typeface typeface = (Typeface) c4020eu0.a(AbstractC3051bG2.b(resources, i, string, i3, i2));
            if (typeface != null) {
                if (cg3 != null) {
                    new Handler(Looper.getMainLooper()).post(new PO1(1, cg3, typeface));
                }
                typefaceA = typeface;
            } else {
                try {
                    if (string.toLowerCase().endsWith(".xml")) {
                        InterfaceC0651Gg0 interfaceC0651Gg0E = AbstractC8646w93.e(resources.getXml(i), resources);
                        if (interfaceC0651Gg0E != null) {
                            typefaceA = AbstractC3051bG2.a(context, interfaceC0651Gg0E, resources, i, string, typedValue.assetCookie, i2, cg3, z);
                        } else if (cg3 != null) {
                            cg3.a(-3);
                        }
                    } else {
                        int i4 = typedValue.assetCookie;
                        Typeface typefaceH = AbstractC3051bG2.a.h(context, resources, i, string, i2);
                        if (typefaceH != null) {
                            c4020eu0.c(AbstractC3051bG2.b(resources, i, string, i4, i2), typefaceH);
                        }
                        if (cg3 != null) {
                            if (typefaceH != null) {
                                new Handler(Looper.getMainLooper()).post(new PO1(1, cg3, typefaceH));
                            } else {
                                cg3.a(-3);
                            }
                        }
                        typefaceA = typefaceH;
                    }
                } catch (IOException | XmlPullParserException unused) {
                    if (cg3 != null) {
                        cg3.a(-3);
                    }
                }
            }
        } else if (cg3 != null) {
            cg3.a(-3);
        }
        if (typefaceA != null || cg3 != null) {
            return typefaceA;
        }
        throw new Resources.NotFoundException("Font resource ID #0x" + Integer.toHexString(i) + " could not be retrieved.");
    }
}
