package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class BG2 {
    public static final Object a = new Object();
    public static volatile boolean b;
    public static volatile boolean c;
    public static final C2544Yl2 d;
    public static final C2544Yl2 e;
    public static final ConcurrentHashMap f;

    static {
        C2544Yl2 c2544Yl2A = U63.a(EnumC8942xG2.HINGLISH);
        d = c2544Yl2A;
        e = c2544Yl2A;
        f = new ConcurrentHashMap();
    }

    public static String a(Context context) {
        Object nu1;
        try {
            nu1 = g(context).getString("ui_choice", null);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return (String) (nu1 instanceof NU1 ? null : nu1);
    }

    public static Context b(Context context, EnumC8942xG2 enumC8942xG2) {
        Object nu1;
        ConcurrentHashMap concurrentHashMap = f;
        Context context2 = (Context) concurrentHashMap.get(enumC8942xG2);
        if (context2 != null) {
            return context2;
        }
        Context applicationContext = context.getApplicationContext();
        Context context3 = context;
        if (applicationContext != null) {
            context3 = applicationContext;
        }
        try {
            Locale localeForLanguageTag = Locale.forLanguageTag(enumC8942xG2.O);
            Configuration configuration = new Configuration();
            configuration.setLocale(localeForLanguageTag);
            configuration.setLayoutDirection(localeForLanguageTag);
            nu1 = context3.createConfigurationContext(configuration);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = context3;
        if (OU1.a(nu1) == null) {
            obj = nu1;
        }
        Context context4 = (Context) obj;
        Context context5 = (Context) concurrentHashMap.putIfAbsent(enumC8942xG2, context4);
        return context5 == null ? context4 : context5;
    }

    public static EnumC8942xG2 c(Context context) {
        if (!b) {
            synchronized (a) {
                d(context);
            }
        }
        return (EnumC8942xG2) d.getValue();
    }

    public static void d(Context context) {
        Object nu1;
        if (b) {
            return;
        }
        try {
            nu1 = g(context).getString("conversation_language", null);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        C2544Yl2 c2544Yl2 = d;
        EnumC8942xG2 enumC8942xG2H = h(a(context), (String) nu1);
        c2544Yl2.getClass();
        c2544Yl2.j(null, enumC8942xG2H);
        b = true;
    }

    public static EnumC8942xG2 e(Context context) {
        Object nu1;
        try {
            nu1 = g(context).getString("conversation_language", null);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        return h(null, (String) nu1);
    }

    public static Context f(Context context) {
        Object nu1;
        EnumC8942xG2 enumC8942xG2C = c(context);
        try {
            Locale locale = context.getResources().getConfiguration().getLocales().get(0);
            nu1 = locale != null ? locale.toLanguageTag() : null;
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        return AbstractC2894ag3.b((String) (nu1 instanceof NU1 ? null : nu1), enumC8942xG2C.O) ? context : b(context, enumC8942xG2C);
    }

    public static SharedPreferences g(Context context) {
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        return context.getSharedPreferences("maya_ui_language", 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0078, code lost:
    
        if (r2.equals("bn_bd") == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00b2, code lost:
    
        if (r2.equals("bn") == false) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x00b9, code lost:
    
        return defpackage.EnumC8942xG2.U;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static defpackage.EnumC8942xG2 h(java.lang.String r2, java.lang.String r3) {
        /*
            uE0 r0 = defpackage.EnumC8942xG2.P
            IF2 r1 = defpackage.IF2.S
            r0.getClass()
            xG2 r2 = defpackage.C8128uE0.f(r2)
            if (r2 != 0) goto Lb9
            if (r3 == 0) goto L20
            java.lang.CharSequence r2 = defpackage.AbstractC5868ln2.s0(r3)
            java.lang.String r2 = r2.toString()
            if (r2 == 0) goto L20
            java.util.Locale r3 = java.util.Locale.ROOT
            java.lang.String r2 = r2.toLowerCase(r3)
            goto L21
        L20:
            r2 = 0
        L21:
            if (r2 != 0) goto L25
            java.lang.String r2 = ""
        L25:
            int r3 = r2.length()
            if (r3 != 0) goto L2c
            goto L34
        L2c:
            java.lang.String r3 = "hinglish"
            boolean r3 = r2.equals(r3)
            if (r3 == 0) goto L38
        L34:
            xG2 r2 = defpackage.EnumC8942xG2.HINGLISH
            goto Lb9
        L38:
            java.util.Set r3 = defpackage.EnumC8942xG2.Q
            boolean r3 = r3.contains(r2)
            if (r3 == 0) goto L44
            xG2 r2 = defpackage.EnumC8942xG2.HINGLISH
            goto Lb9
        L44:
            java.lang.Object r3 = r1.k(r2)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            boolean r3 = r3.booleanValue()
            if (r3 != 0) goto L54
            xG2 r2 = defpackage.EnumC8942xG2.HINGLISH
            goto Lb9
        L54:
            int r3 = r2.hashCode()
            r0 = 3148(0xc4c, float:4.411E-42)
            if (r3 == r0) goto Lac
            r0 = 3241(0xca9, float:4.542E-42)
            if (r3 == r0) goto La0
            r0 = 3329(0xd01, float:4.665E-42)
            if (r3 == r0) goto L94
            r0 = 3511(0xdb7, float:4.92E-42)
            if (r3 == r0) goto L88
            r0 = 3741(0xe9d, float:5.242E-42)
            if (r3 == r0) goto L7b
            r0 = 93876501(0x5987115, float:1.4335551E-35)
            if (r3 == r0) goto L72
            goto Lb4
        L72:
            java.lang.String r3 = "bn_bd"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto Lb7
            goto Lb4
        L7b:
            java.lang.String r3 = "ur"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L85
            goto Lb4
        L85:
            xG2 r2 = defpackage.EnumC8942xG2.URDU
            goto Lb9
        L88:
            java.lang.String r3 = "ne"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L91
            goto Lb4
        L91:
            xG2 r2 = defpackage.EnumC8942xG2.NEPALI
            goto Lb9
        L94:
            java.lang.String r3 = "hi"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto L9d
            goto Lb4
        L9d:
            xG2 r2 = defpackage.EnumC8942xG2.HINDI
            goto Lb9
        La0:
            java.lang.String r3 = "en"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto La9
            goto Lb4
        La9:
            xG2 r2 = defpackage.EnumC8942xG2.ENGLISH
            goto Lb9
        Lac:
            java.lang.String r3 = "bn"
            boolean r2 = r2.equals(r3)
            if (r2 != 0) goto Lb7
        Lb4:
            xG2 r2 = defpackage.EnumC8942xG2.ENGLISH
            goto Lb9
        Lb7:
            xG2 r2 = defpackage.EnumC8942xG2.BANGLA
        Lb9:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.BG2.h(java.lang.String, java.lang.String):xG2");
    }

    public static Context i(Context context) {
        Object nu1;
        try {
            Locale localeForLanguageTag = Locale.forLanguageTag(c(context).O);
            Configuration configuration = new Configuration();
            configuration.setLocale(localeForLanguageTag);
            configuration.setLayoutDirection(localeForLanguageTag);
            nu1 = context.createConfigurationContext(configuration);
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        Object obj = context;
        if (OU1.a(nu1) == null) {
            obj = nu1;
        }
        return (Context) obj;
    }
}
