package defpackage;

import android.net.Network;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocketFactory;
import org.json.JSONObject;

/* JADX INFO: renamed from: zr0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9633zr0 {
    public static final C0432Ed1 d;
    public final C4273fq1 a;
    public volatile InterfaceC0035Ai0 b;
    public volatile C5911ly1 c;

    static {
        Pattern pattern = C0432Ed1.d;
        d = AbstractC2983b13.b("application/json");
    }

    public C9633zr0() {
        C4005eq1 c4005eq1 = new C4005eq1();
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        c4005eq1.b(2500L, timeUnit);
        c4005eq1.e(2500L, timeUnit);
        c4005eq1.f(2500L, timeUnit);
        this.a = new C4273fq1(c4005eq1);
    }

    public final C4273fq1 a(Network network) {
        if (network == null) {
            return this.a;
        }
        C5911ly1 c5911ly1 = this.c;
        if (c5911ly1 != null) {
            Network network2 = (Network) c5911ly1.O;
            C4273fq1 c4273fq1 = (C4273fq1) c5911ly1.P;
            if (AbstractC2894ag3.b(network2, network)) {
                return c4273fq1;
            }
        }
        C4005eq1 c4005eq1A = this.a.a();
        SocketFactory socketFactory = network.getSocketFactory();
        if (socketFactory instanceof SSLSocketFactory) {
            throw new IllegalArgumentException("socketFactory instanceof SSLSocketFactory".toString());
        }
        if (!socketFactory.equals(c4005eq1A.o)) {
            c4005eq1A.C = null;
        }
        c4005eq1A.o = socketFactory;
        C4273fq1 c4273fq2 = new C4273fq1(c4005eq1A);
        this.c = new C5911ly1(network, c4273fq2);
        return c4273fq2;
    }

    public final C5062in b(InterfaceC0035Ai0 interfaceC0035Ai0) {
        try {
            LT1 lt1 = (LT1) interfaceC0035Ai0.a();
            InterfaceC0035Ai0 interfaceC0035Ai1 = this.b;
            GU1 gu1F = a(interfaceC0035Ai1 != null ? (Network) interfaceC0035Ai1.a() : null).b(lt1).f();
            try {
                C6026mO1 c6026mO1 = gu1F.U;
                String strY = c6026mO1 != null ? c6026mO1.y() : null;
                if (strY == null) {
                    strY = "";
                }
                C5062in c5062in = AbstractC8011tn2.o(strY) ? null : new C5062in(gu1F.R, new JSONObject(strY));
                AbstractC8254uh3.a(gu1F, null);
                return c5062in;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC8254uh3.a(gu1F, th);
                    throw th2;
                }
            }
        } catch (Exception e) {
            e.getMessage();
            return null;
        }
    }

    public final C5062in c(String str, String str2, String str3, JSONObject jSONObject) {
        String strB = AbstractC4053f13.b(str);
        if (strB == null) {
            return null;
        }
        return b(new C2397Xb(this, strB, str2, str3, jSONObject));
    }
}
