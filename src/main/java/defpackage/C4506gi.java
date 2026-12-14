package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import com.getmaya.android.MayaApplication;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: gi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C4506gi {
    public static final C4506gi a = new C4506gi();
    public static final C9126xy1 b;
    public static final C9126xy1 c;
    public static final C9126xy1 d;
    public static final C9126xy1 e;
    public static final C9126xy1 f;
    public static volatile boolean g;

    static {
        F91 f91 = AbstractC8227uc1.b;
        H53 h53 = H53.Y;
        b = T03.h(f91, h53);
        EnumC4319g11.R.getClass();
        c = T03.h(EnumC4319g11.S, h53);
        EnumC7691sc1.S.getClass();
        d = T03.h(EnumC7691sc1.T, h53);
        EnumC3516d11.R.getClass();
        e = T03.h(EnumC3516d11.S, h53);
        EnumC7423rc1.R.getClass();
        f = T03.h(EnumC7423rc1.S, h53);
    }

    public static EnumC3516d11 b() {
        return (EnumC3516d11) e.getValue();
    }

    public static F91 c() {
        return (F91) b.getValue();
    }

    public static EnumC7423rc1 d() {
        return (EnumC7423rc1) f.getValue();
    }

    public static EnumC7691sc1 e() {
        return (EnumC7691sc1) d.getValue();
    }

    public static void f(Context context, String str, String str2) {
        try {
            context.getApplicationContext().getSharedPreferences("maya_theme", 0).edit().putString(str, str2).apply();
        } catch (Throwable unused) {
        }
    }

    public final void a() {
        Object next;
        Object next2;
        if (g) {
            return;
        }
        synchronized (this) {
            if (g) {
                return;
            }
            g = true;
            Context context = MayaApplication.O;
            Context context2 = MayaApplication.O;
            if (context2 == null) {
                return;
            }
            try {
                SharedPreferences sharedPreferences = context2.getSharedPreferences("maya_theme", 0);
                if (!sharedPreferences.getBoolean("clay_moved_v1", false)) {
                    SharedPreferences.Editor editorPutString = sharedPreferences.edit().putString("palette", AbstractC8227uc1.b.a);
                    EnumC7423rc1.R.getClass();
                    SharedPreferences.Editor editorPutString2 = editorPutString.putString("surface_style", EnumC7423rc1.S.O);
                    EnumC4319g11.R.getClass();
                    editorPutString2.putString("font", EnumC4319g11.S.O).putBoolean("clay_moved_v1", true).apply();
                }
                List list = AbstractC8227uc1.a;
                Object obj = null;
                b.setValue(AbstractC8227uc1.a(sharedPreferences.getString("palette", null)));
                C6718oz0 c6718oz0 = EnumC4319g11.R;
                String string = sharedPreferences.getString("font", null);
                c6718oz0.getClass();
                Iterator it = EnumC4319g11.a0.iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!AbstractC2894ag3.b(((EnumC4319g11) next).O, string));
                EnumC4319g11 enumC4319g11 = (EnumC4319g11) next;
                if (enumC4319g11 == null) {
                    enumC4319g11 = EnumC4319g11.S;
                }
                c.setValue(enumC4319g11);
                UF0 uf0 = EnumC7691sc1.S;
                String string2 = sharedPreferences.getString("text_scale", null);
                uf0.getClass();
                d.setValue(UF0.n(string2));
                C7781sx0 c7781sx0 = EnumC3516d11.R;
                String string3 = sharedPreferences.getString("corners", null);
                c7781sx0.getClass();
                Iterator it2 = EnumC3516d11.U.iterator();
                do {
                    if (!it2.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it2.next();
                } while (!AbstractC2894ag3.b(((EnumC3516d11) next2).O, string3));
                EnumC3516d11 enumC3516d11 = (EnumC3516d11) next2;
                if (enumC3516d11 == null) {
                    enumC3516d11 = EnumC3516d11.S;
                }
                e.setValue(enumC3516d11);
                C8128uE0 c8128uE0 = EnumC7423rc1.R;
                String string4 = sharedPreferences.getString("surface_style", null);
                c8128uE0.getClass();
                for (Object obj2 : EnumC7423rc1.X) {
                    if (AbstractC2894ag3.b(((EnumC7423rc1) obj2).O, string4)) {
                        obj = obj2;
                        break;
                    }
                }
                EnumC7423rc1 enumC7423rc1 = (EnumC7423rc1) obj;
                if (enumC7423rc1 == null) {
                    enumC7423rc1 = EnumC7423rc1.S;
                }
                f.setValue(enumC7423rc1);
            } catch (Throwable unused) {
            }
        }
    }
}
