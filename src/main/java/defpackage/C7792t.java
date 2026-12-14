package defpackage;

import android.os.Looper;
import android.view.Choreographer;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7792t extends HH0 implements InterfaceC0035Ai0 {
    public static final C7792t Q = new C7792t(0, 0);
    public static final C7792t R = new C7792t(0, 1);
    public static final C7792t S = new C7792t(0, 2);
    public static final C7792t T = new C7792t(0, 3);
    public static final C7792t U = new C7792t(0, 4);
    public static final C7792t V = new C7792t(0, 5);
    public static final C7792t W = new C7792t(0, 6);
    public static final C7792t X = new C7792t(0, 7);
    public static final C7792t Y = new C7792t(0, 8);
    public static final C7792t Z = new C7792t(0, 9);
    public static final C7792t a0 = new C7792t(0, 10);
    public static final C7792t b0 = new C7792t(0, 11);
    public static final C7792t c0 = new C7792t(0, 12);
    public static final C7792t d0 = new C7792t(0, 13);
    public static final C7792t e0 = new C7792t(0, 14);
    public static final C7792t f0 = new C7792t(0, 15);
    public static final C7792t g0 = new C7792t(0, 16);
    public static final C7792t h0 = new C7792t(0, 17);
    public static final C7792t i0 = new C7792t(0, 18);
    public static final C7792t j0 = new C7792t(0, 19);
    public static final C7792t k0 = new C7792t(0, 20);
    public static final C7792t l0 = new C7792t(0, 21);
    public static final C7792t m0 = new C7792t(0, 22);
    public static final C7792t n0 = new C7792t(0, 23);
    public static final C7792t o0 = new C7792t(0, 24);
    public static final C7792t p0 = new C7792t(0, 25);
    public static final C7792t q0 = new C7792t(0, 26);
    public static final C7792t r0 = new C7792t(0, 27);
    public static final C7792t s0 = new C7792t(0, 28);
    public static final C7792t t0 = new C7792t(0, 29);
    public final /* synthetic */ int P;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7792t(int i, int i2) {
        super(i);
        this.P = i2;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        Choreographer choreographer;
        UG2 ug2 = UG2.a;
        switch (this.P) {
            case 0:
                C2544Yl2 c2544Yl2 = TC0.a;
                Boolean bool = Boolean.TRUE;
                c2544Yl2.getClass();
                c2544Yl2.j(null, bool);
                return ug2;
            case 1:
                return T03.h(Boolean.FALSE, H53.Y);
            case 2:
                return T03.h(Boolean.FALSE, H53.Y);
            case 3:
                return ug2;
            case 4:
                PN1.O.getClass();
                return Integer.valueOf(PN1.P.f(2147418112) + 65536);
            case 5:
                return UUID.randomUUID().toString();
            case 6:
                return ug2;
            case 7:
                return Long.valueOf(System.currentTimeMillis());
            case 8:
                return Executors.newSingleThreadScheduledExecutor(new ThreadFactoryC2989b3(1));
            case 9:
                C4005eq1 c4005eq1 = new C4005eq1();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                c4005eq1.b(20L, timeUnit);
                c4005eq1.e(45L, timeUnit);
                c4005eq1.f(60L, timeUnit);
                return new C4273fq1(c4005eq1);
            case 10:
                List list = X7.q;
                C4005eq1 c4005eq1A = AbstractC6235n93.c().a();
                c4005eq1A.a(8000L, TimeUnit.MILLISECONDS);
                return new C4273fq1(c4005eq1A);
            case 11:
                C0432Ed1 c0432Ed1 = C8648wA0.a;
                C4005eq1 c4005eq1A2 = C8648wA0.c().a();
                TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
                c4005eq1A2.b(15000L, timeUnit2);
                c4005eq1A2.e(15000L, timeUnit2);
                c4005eq1A2.f(15000L, timeUnit2);
                c4005eq1A2.a(15000L, timeUnit2);
                c4005eq1A2.f = false;
                return new C4273fq1(c4005eq1A2);
            case 12:
                AndroidCompositionLocals_androidKt.b("LocalConfiguration");
                throw null;
            case TYPE_UINT32_VALUE:
                AndroidCompositionLocals_androidKt.b("LocalContext");
                throw null;
            case TYPE_ENUM_VALUE:
                AndroidCompositionLocals_androidKt.b("LocalImageVectorCache");
                throw null;
            case TYPE_SFIXED32_VALUE:
                AndroidCompositionLocals_androidKt.b("LocalResourceIdCache");
                throw null;
            case 16:
                AndroidCompositionLocals_androidKt.b("LocalSavedStateRegistryOwner");
                throw null;
            case TYPE_SINT32_VALUE:
                AndroidCompositionLocals_androidKt.b("LocalView");
                throw null;
            case TYPE_SINT64_VALUE:
                return UUID.randomUUID();
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                return "DEFAULT_TEST_TAG";
            case 20:
                return UUID.randomUUID();
            case 21:
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    choreographer = Choreographer.getInstance();
                } else {
                    AX ax = AbstractC5651l00.a;
                    choreographer = (Choreographer) AbstractC5030if3.g(AbstractC8996xU0.a, new C9297yc(2, null));
                }
                C0114Bc c0114Bc = new C0114Bc(choreographer, Ub3.d(Looper.getMainLooper()));
                return AbstractC1743Qt1.b(c0114Bc, c0114Bc.Y);
            case 26:
                C1381Nh.O.c("settings");
            case 22:
            case 23:
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
            case 25:
                return ug2;
            case 27:
                Map map = AbstractC4774hi.b;
                LinkedHashMap linkedHashMap = new LinkedHashMap(PU0.f(map.size()));
                for (Map.Entry entry : map.entrySet()) {
                    Set set = AbstractC4774hi.a;
                    linkedHashMap.put(AbstractC4774hi.a((String) entry.getKey()), entry.getValue());
                }
                return linkedHashMap;
            case 28:
                Map map2 = AbstractC4774hi.c;
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(PU0.f(map2.size()));
                for (Map.Entry entry2 : map2.entrySet()) {
                    Set set2 = AbstractC4774hi.a;
                    linkedHashMap2.put(AbstractC4774hi.a((String) entry2.getKey()), entry2.getValue());
                }
                return linkedHashMap2;
            default:
                Set setI = B52.i("maisenjar", "mesenjar", "messanger", "mesenyjar", "myasenyjar");
                HashSet hashSet = new HashSet();
                Iterator it = setI.iterator();
                while (it.hasNext()) {
                    hashSet.add(AbstractC4774hi.a((String) it.next()));
                }
                return hashSet;
        }
    }
}
