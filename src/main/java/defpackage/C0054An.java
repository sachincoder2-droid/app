package defpackage;

import android.content.Context;
import android.provider.Settings;
import java.nio.charset.Charset;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: renamed from: An, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0054An {
    public static final C3208br2 a = new C3208br2(C2921an.R);

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static LT1 a(Context context, C3724dn c3724dn, String str) {
        Object nu1;
        Object nu2;
        try {
            nu1 = Settings.Secure.getString(context.getContentResolver(), "android_id");
        } catch (Throwable th) {
            nu1 = new NU1(th);
        }
        if (nu1 instanceof NU1) {
            nu1 = null;
        }
        String str2 = (String) nu1;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        String strValueOf = String.valueOf(System.currentTimeMillis() / 1000.0d);
        String strF = AbstractC6079mb1.f("GET:", c3724dn.a, "/", str, ".mp4");
        KT1 kt1 = new KT1();
        kt1.f(AbstractC1329Mu.j(AbstractC6079mb1.i(AbstractC7291r63.d("V+VWCrcycZx2shj3IZvkM1D/ThOqbQ=="), "/api/android/avatar/"), c3724dn.a, "/", str, ".mp4"));
        kt1.c.g("X-Maya-Device", str2);
        kt1.c.g("X-Maya-Ts", strValueOf);
        String strD = AbstractC7291r63.d("D6YXT/cwPYEgsV7+ede3Lgj1R0zwPTrXIbMIr3jSvCxd9BFM9G5tgyfmWa8hg7YoDfcWTqFua9Ep5g2odoOwKw==");
        String str4 = str3;
        if (strD.length() != 0) {
            try {
                Mac mac = Mac.getInstance("HmacSHA256");
                Charset charset = SD.a;
                mac.init(new SecretKeySpec(strD.getBytes(charset), "HmacSHA256"));
                mac.update(strValueOf.getBytes(charset));
                mac.update((byte) 46);
                mac.update(strF.getBytes(charset));
                nu2 = AbstractC0450Ei.D(mac.doFinal(), "", null, null, C9616zn.Q, 30);
            } catch (Throwable th2) {
                nu2 = new NU1(th2);
            }
            Object obj = str3;
            if (!(nu2 instanceof NU1)) {
                obj = nu2;
            }
            str4 = (String) obj;
        }
        kt1.c.g("X-Maya-Sig", str4);
        return kt1.a();
    }
}
