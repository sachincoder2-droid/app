package defpackage;

import android.graphics.Typeface;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: Eg0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0443Eg0 {
    public static final C0443Eg0 a = new C0443Eg0();
    public static final Map b = PU0.g(new C5911ly1(EnumC4319g11.W, AbstractC7442rg0.Q), new C5911ly1(EnumC4319g11.X, AbstractC7442rg0.R), new C5911ly1(EnumC4319g11.Y, AbstractC7442rg0.S));
    public static final HashMap c = new HashMap();
    public static final HashMap d = new HashMap();

    public static Typeface a(EnumC4319g11 enumC4319g11) {
        List listI;
        Typeface typeface;
        Object nu1;
        int iOrdinal = enumC4319g11.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
            listI = Q50.O;
        } else if (iOrdinal == 3) {
            listI = AbstractC6820pM.i("/system/fonts/NotoSerif-Regular.ttf", "/system/fonts/Roboto-Serif.ttf");
        } else if (iOrdinal == 4) {
            listI = AbstractC6820pM.i("/system/fonts/DroidSansMono.ttf", "/system/fonts/CutiveMono.ttf", "/system/fonts/RobotoMono-Regular.ttf");
        } else {
            if (iOrdinal != 5) {
                throw new C6288nN();
            }
            listI = AbstractC6820pM.i("/system/fonts/DancingScript-Regular.ttf", "/system/fonts/ComingSoon.ttf");
        }
        Iterator it = listI.iterator();
        while (true) {
            typeface = null;
            if (!it.hasNext()) {
                break;
            }
            File file = new File((String) it.next());
            if (file.exists()) {
                try {
                    nu1 = Typeface.createFromFile(file);
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                typeface = (Typeface) (nu1 instanceof NU1 ? null : nu1);
                if (typeface != null) {
                    break;
                }
            }
        }
        return typeface;
    }
}
