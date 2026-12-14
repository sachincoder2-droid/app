package defpackage;

import android.content.SharedPreferences;
import android.graphics.SurfaceTexture;
import android.os.SystemClock;
import android.view.View;
import android.view.inputmethod.InputConnection;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: renamed from: Zm0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2650Zm0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2650Zm0(Object obj, int i) {
        super(1);
        this.P = i;
        this.Q = obj;
    }

    /* JADX WARN: Code duplicated, block: B:178:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:180:0x03fd  */
    /* JADX WARN: Code duplicated, block: B:72:0x01ae  */
    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        HI0 hi0;
        C7880tJ0 c7880tJ0;
        int i;
        String str;
        long jA;
        List listQ0;
        int i2 = -1;
        float f = 0.0f;
        int i3 = 1;
        switch (this.P) {
            case 0:
                MJ2 mj2 = (MJ2) obj;
                C2922an0 c2922an0 = (C2922an0) this.Q;
                c2922an0.g(mj2);
                InterfaceC0139Bi0 interfaceC0139Bi0 = c2922an0.i;
                if (interfaceC0139Bi0 != null) {
                    interfaceC0139Bi0.k(mj2);
                }
                return UG2.a;
            case 1:
                return new WB0(Kf3.a(0, ((GY) obj).V(((C1722Qo0) this.Q).a)));
            case 2:
                ((Number) obj).longValue();
                return Long.valueOf(SystemClock.uptimeMillis() - ((TU1) this.Q).a);
            case 3:
                int i4 = PV2.l;
                return ((PV2) this.Q).c(Hg3.a((String) obj));
            case 4:
                String str2 = (String) AbstractC6552oM.L(((Number) obj).intValue(), ((C1954Su0) this.Q).Q);
                if (str2 != null && (!AbstractC8011tn2.u(str2, "<", false) || !AbstractC8011tn2.l(str2, ">", false))) {
                    i2 = 0;
                    for (int i5 = 0; i5 < str2.length(); i5++) {
                        char cCharAt = str2.charAt(i5);
                        if (cCharAt != 9601 && !Qg3.j(cCharAt)) {
                            i2++;
                        }
                    }
                }
                return Integer.valueOf(i2);
            case 5:
                C8845wv0 c8845wv0 = (C8845wv0) ((C1750Qv0) this.Q).k.get(Long.valueOf(((Number) obj).longValue()));
                if (c8845wv0 == null) {
                    return null;
                }
                Map map = QA2.a;
                return AbstractC6552oM.o0(QA2.h(c8845wv0.d));
            case 6:
                return Boolean.valueOf(((double[]) this.Q)[((Number) obj).intValue()] > 0.0d);
            case 7:
                C8853wx0 c8853wx0 = (C8853wx0) obj;
                ConcurrentHashMap.KeySetView keySetView = AbstractC9121xx0.a;
                C7513rx0 c7513rx0 = (C7513rx0) this.Q;
                List listSingletonList = Collections.singletonList(c7513rx0);
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : c8853wx0.b) {
                    if (!AbstractC2894ag3.b(((C7513rx0) obj2).a, c7513rx0.a)) {
                        arrayList.add(obj2);
                    }
                }
                return C8853wx0.a(c8853wx0, AbstractC6552oM.c0(arrayList, listSingletonList));
            case 8:
                InputConnectionC5875lp1 inputConnectionC5875lp1 = (InputConnectionC5875lp1) obj;
                InputConnection inputConnection = inputConnectionC5875lp1.b;
                if (inputConnection != null) {
                    inputConnectionC5875lp1.a(inputConnection);
                    inputConnectionC5875lp1.b = null;
                }
                SA0 sa0 = (SA0) this.Q;
                C8266uk1 c8266uk1 = sa0.d;
                int i6 = c8266uk1.Q;
                if (i6 > 0) {
                    Object[] objArr = c8266uk1.O;
                    int i7 = 0;
                    do {
                        if (AbstractC2894ag3.b((WeakReference) objArr[i7], inputConnectionC5875lp1)) {
                            i2 = i7;
                        } else {
                            i7++;
                        }
                    } while (i7 < i6);
                }
                C8266uk1 c8266uk2 = sa0.d;
                if (i2 >= 0) {
                    c8266uk2.o(i2);
                }
                if (c8266uk2.l()) {
                    sa0.b.a();
                }
                return UG2.a;
            case 9:
                C9502zM2 c9502zM2 = (C9502zM2) obj;
                EC0 ec0 = (EC0) this.Q;
                ec0.getClass();
                File file = AbstractC3806e6.a;
                int i8 = c9502zM2.a;
                AbstractC3806e6.c("[intimacy] voice-age " + AbstractC7055qD2.B(i8) + " median=" + ((int) c9502zM2.b) + "Hz voiced=" + c9502zM2.c);
                if (c9502zM2.a == 1) {
                    ec0.h++;
                    int i9 = ec0.h;
                    int size = ec0.g.size();
                    if (i9 >= 3 || (i9 >= 1 && size >= 1)) {
                        ec0.a("VOICE_LIKELY_MINOR_x" + ec0.h);
                    } else {
                        AbstractC0094Ax.u("[intimacy] voice-age unconfirmed hits=", ec0.h, " — confirming");
                        AM2 am2 = ec0.k;
                        am2.l = true;
                        am2.j = System.currentTimeMillis() + 45000;
                    }
                }
                return UG2.a;
            case 10:
                return new P2((C6517oD0) this.Q, 7);
            case 11:
                View view = (View) this.Q;
                boolean keepScreenOn = view.getKeepScreenOn();
                view.setKeepScreenOn(true);
                return new C4375gD0(view, keepScreenOn);
            case 12:
                Throwable th = (Throwable) obj;
                ZD0 zd0 = (ZD0) this.Q;
                if (th == null) {
                    if (!zd0.O.isDone()) {
                        throw new IllegalArgumentException("Failed requirement.".toString());
                    }
                } else if (th instanceof CancellationException) {
                    zd0.O.cancel(true);
                } else {
                    C52 c52 = zd0.O;
                    Throwable cause = th.getCause();
                    if (cause != null) {
                        th = cause;
                    }
                    c52.k(th);
                }
                return UG2.a;
            case TYPE_UINT32_VALUE:
                float f2 = -((Number) obj).floatValue();
                DJ0 dj0 = (DJ0) this.Q;
                if ((f2 >= 0.0f || dj0.d()) && (f2 <= 0.0f || dj0.a())) {
                    if (Math.abs(dj0.e) > 0.5f) {
                        throw new IllegalStateException(("entered drag with non-zero pending scroll: " + dj0.e).toString());
                    }
                    float f3 = dj0.e + f2;
                    dj0.e = f3;
                    if (Math.abs(f3) > 0.5f) {
                        C7344rJ0 c7344rJ0 = (C7344rJ0) dj0.c.getValue();
                        float f4 = dj0.e;
                        int iL = AbstractC7404rY0.l(f4);
                        if (c7344rJ0.e) {
                            hi0 = dj0.h;
                            if (hi0 != null) {
                                hi0.k();
                            }
                            dj0.h(f4 - dj0.e, dj0.g());
                        } else {
                            List list = c7344rJ0.g;
                            if (list.isEmpty() || (c7880tJ0 = c7344rJ0.a) == null || (i = c7344rJ0.b - iL) < 0 || i >= c7880tJ0.h) {
                                hi0 = dj0.h;
                                if (hi0 != null) {
                                    hi0.k();
                                }
                                dj0.h(f4 - dj0.e, dj0.g());
                            } else {
                                C7612sJ0 c7612sJ0 = (C7612sJ0) AbstractC6552oM.I(list);
                                C7612sJ0 c7612sJ1 = (C7612sJ0) AbstractC6552oM.R(list);
                                c7612sJ0.getClass();
                                c7612sJ1.getClass();
                                int i10 = c7344rJ0.i;
                                int i11 = c7344rJ0.h;
                                EnumC1855Rv1 enumC1855Rv1 = c7344rJ0.k;
                                if (iL >= 0 ? Math.min(i11 - AbstractC3434ch3.d(c7612sJ0, enumC1855Rv1), i10 - AbstractC3434ch3.d(c7612sJ1, enumC1855Rv1)) <= iL : Math.min((AbstractC3434ch3.d(c7612sJ0, enumC1855Rv1) + c7612sJ0.n) - i11, (AbstractC3434ch3.d(c7612sJ1, enumC1855Rv1) + c7612sJ1.n) - i10) <= (-iL)) {
                                    hi0 = dj0.h;
                                    if (hi0 != null) {
                                        hi0.k();
                                    }
                                    dj0.h(f4 - dj0.e, dj0.g());
                                } else {
                                    c7344rJ0.b -= iL;
                                    int size2 = list.size();
                                    int i12 = 0;
                                    while (i12 < size2) {
                                        C7612sJ0 c7612sJ2 = (C7612sJ0) list.get(i12);
                                        c7612sJ2.getClass();
                                        long j = c7612sJ2.q;
                                        boolean z = c7612sJ2.c;
                                        c7612sJ2.q = Kf3.a(z ? (int) (j >> 32) : ((int) (j >> 32)) + iL, z ? ((int) (j & 4294967295L)) + iL : (int) (j & 4294967295L));
                                        int size3 = c7612sJ2.g.size();
                                        for (int i13 = 0; i13 < size3; i13++) {
                                            c7612sJ2.j.a(i13, c7612sJ2.b);
                                        }
                                        i12++;
                                        c7344rJ0 = c7344rJ0;
                                    }
                                    c7344rJ0.d = iL;
                                    if (!c7344rJ0.c && iL > 0) {
                                        c7344rJ0.c = true;
                                    }
                                    dj0.f(c7344rJ0, true);
                                    dj0.p.setValue(UG2.a);
                                    dj0.h(f4 - dj0.e, c7344rJ0);
                                }
                            }
                        }
                    }
                    if (Math.abs(dj0.e) > 0.5f) {
                        f2 -= dj0.e;
                        dj0.e = 0.0f;
                    }
                    f = f2;
                }
                return Float.valueOf(-f);
            case TYPE_ENUM_VALUE:
                return new P2((QJ0) this.Q, 9);
            case TYPE_SFIXED32_VALUE:
                return new P2((YJ0) this.Q, 11);
            case 16:
                float f5 = -((Number) obj).floatValue();
                C9224yK0 c9224yK0 = (C9224yK0) this.Q;
                if ((f5 >= 0.0f || c9224yK0.d()) && (f5 <= 0.0f || c9224yK0.a())) {
                    if (Math.abs(c9224yK0.h) > 0.5f) {
                        throw new IllegalStateException(("entered drag with non-zero pending scroll: " + c9224yK0.h).toString());
                    }
                    float f6 = c9224yK0.h + f5;
                    c9224yK0.h = f6;
                    if (Math.abs(f6) > 0.5f) {
                        C7348rK0 c7348rK0 = (C7348rK0) c9224yK0.f.getValue();
                        float f7 = c9224yK0.h;
                        int iRound = Math.round(f7);
                        C7348rK0 c7348rK1 = c9224yK0.c;
                        boolean zF = c7348rK0.f(iRound, !c9224yK0.b);
                        if (zF && c7348rK1 != null) {
                            zF = c7348rK1.f(iRound, true);
                        }
                        if (zF) {
                            c9224yK0.g(c7348rK0, c9224yK0.b, true);
                            c9224yK0.v.setValue(UG2.a);
                            c9224yK0.i(f7 - c9224yK0.h, c7348rK0);
                        } else {
                            HI0 hi1 = c9224yK0.k;
                            if (hi1 != null) {
                                hi1.k();
                            }
                            c9224yK0.i(f7 - c9224yK0.h, c9224yK0.h());
                        }
                    }
                    if (Math.abs(c9224yK0.h) > 0.5f) {
                        f5 -= c9224yK0.h;
                        c9224yK0.h = 0.0f;
                    }
                    f = f5;
                }
                return Float.valueOf(-f);
            case TYPE_SINT32_VALUE:
                AP0 ap0 = AP0.a;
                try {
                    ((GU1) this.Q).close();
                    break;
                } catch (Throwable unused) {
                }
                return UG2.a;
            case TYPE_SINT64_VALUE:
                ((C8440vP0) this.Q).a(new C9512zP0((C4420gO1) obj, i3));
                return UG2.a;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                int iOrdinal = ((FT0) this.Q).c(((Number) obj).intValue()).ordinal();
                if (iOrdinal == 0) {
                    return "laal";
                }
                if (iOrdinal == 1) {
                    return "hari";
                }
                if (iOrdinal == 2) {
                    return "peeli";
                }
                if (iOrdinal == 3) {
                    return "neeli";
                }
                throw new C6288nN();
            case 20:
                C5625ku c5625ku = (C5625ku) obj;
                Long l = (Long) this.Q;
                if (l == null) {
                    str = "";
                } else if (c5625ku.a == l.longValue()) {
                    str = " (active)";
                } else {
                    str = "";
                }
                return NK.h(new StringBuilder(), c5625ku.b, str);
            case 21:
                return ((C6601oY0) this.Q).e(((Number) obj).intValue());
            case 22:
                long j2 = ((C1935Sp1) obj).a;
                ((C4964iQ1) this.Q).O = 0.0f;
                return UG2.a;
            case 23:
                C2195Vc1 c2195Vc1 = (C2195Vc1) this.Q;
                AbstractC5030if3.f(c2195Vc1.x, null, 0, new C1987Tc1(c2195Vc1, (SurfaceTexture) obj, null), 3);
                return UG2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return Boolean.valueOf(((HashSet) this.Q).contains(Long.valueOf(((C3952ee1) obj).a)));
            case 25:
                return NK.e(((Number) obj).longValue(), ((C6630oe1) this.Q).q);
            case 26:
                long jLongValue = ((Number) obj).longValue();
                C2203Ve1 c2203Ve1 = (C2203Ve1) this.Q;
                long jA2 = c2203Ve1.n.a();
                C4874i50 c4874i50 = c2203Ve1.n;
                synchronized (c4874i50) {
                    try {
                        if (jLongValue <= 0) {
                            jA = c4874i50.a();
                        } else {
                            c4874i50.a.h(Long.valueOf(jLongValue));
                            while (true) {
                                C8791wi c8791wi = c4874i50.a;
                                if (c8791wi.Q > 5) {
                                    c8791wi.o();
                                } else {
                                    jA = c4874i50.a();
                                }
                            }
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                try {
                    SharedPreferences.Editor editorEdit = c2203Ve1.a.getSharedPreferences("memory_v3", 0).edit();
                    C4874i50 c4874i51 = c2203Ve1.n;
                    synchronized (c4874i51) {
                        listQ0 = AbstractC6552oM.q0(c4874i51.a);
                    }
                    editorEdit.putString("recall_embed_ms", AbstractC6552oM.Q(listQ0, ",", null, null, null, 62)).apply();
                } catch (Throwable unused2) {
                }
                if (jA != jA2) {
                    File file2 = AbstractC3806e6.a;
                    StringBuilder sbA = AbstractC2868ab2.a(jA, "[memory] recall deadline_ms=", " was=");
                    sbA.append(jA2);
                    sbA.append(" embed_ms=");
                    sbA.append(jLongValue);
                    AbstractC3806e6.c(sbA.toString());
                }
                return UG2.a;
            case 27:
                long jLongValue2 = ((Number) obj).longValue();
                C4521gl1.s = 0.0f;
                C6931pl1 c6931pl1 = C8806wl1.b;
                ((C4521gl1) this.Q).getClass();
                long jC = C4521gl1.c(jLongValue2);
                synchronized (c6931pl1) {
                    c6931pl1.l = jC;
                    c6931pl1.m = false;
                    c6931pl1.n = c6931pl1.c(jC);
                }
                return UG2.a;
            case 28:
                String str3 = (String) obj;
                C2127Ul1 c2127Ul1 = (C2127Ul1) this.Q;
                ArrayList arrayList2 = c2127Ul1.b;
                Collection collectionValues = ((Map) c2127Ul1.f.getValue()).values();
                ArrayList arrayList3 = new ArrayList();
                Iterator it = collectionValues.iterator();
                while (it.hasNext()) {
                    AbstractC8159uM.u(((C1815Rl1) it.next()).b, arrayList3);
                }
                return Boolean.valueOf(!AbstractC6552oM.c0((List) c2127Ul1.i.getValue(), AbstractC6552oM.c0(arrayList3, arrayList2)).contains(str3));
            default:
                float fI = ((C5398k30) this.Q).a.i();
                return new WB0(Float.isNaN(fI) ? 0L : Kf3.a(AbstractC7404rY0.l(fI), 0));
        }
    }
}
