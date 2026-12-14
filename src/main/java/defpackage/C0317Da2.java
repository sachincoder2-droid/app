package defpackage;

import android.content.Context;
import android.net.nsd.NsdServiceInfo;
import android.os.SystemClock;
import android.view.accessibility.AccessibilityNodeInfo;
import com.getmaya.android.automation.MayaAccessibilityService;
import java.net.InetAddress;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: Da2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0317Da2 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;
    public final /* synthetic */ Object S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0317Da2(I i, C6956pr2 c6956pr2) {
        super(1);
        this.P = 0;
        MP mp = MP.n0;
        this.Q = i;
        this.R = c6956pr2;
        this.S = mp;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x023e  */
    /* JADX WARN: Code duplicated, block: B:114:0x02b4  */
    /* JADX WARN: Code duplicated, block: B:167:0x03a0 A[Catch: all -> 0x036d, TRY_ENTER, TRY_LEAVE, TryCatch #0 {, blocks: (B:136:0x0344, B:137:0x034d, B:139:0x0353, B:150:0x0377, B:153:0x037e, B:154:0x0382, B:156:0x0388, B:158:0x0392, B:161:0x0396, B:162:0x0399, B:167:0x03a0), top: B:186:0x0344 }] */
    /* JADX WARN: Code duplicated, block: B:95:0x01eb  */
    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) throws JSONException {
        UG2 ug2;
        UG2 ug3;
        C7192qj2 c7192qj2C;
        MA2 ma2A;
        C7192qj2 c7192qj2C2;
        MA2 ma2A2;
        C7192qj2 c7192qj2C3;
        MA2 ma2A3;
        boolean z = true;
        int i = 0;
        C7192qj2 c7192qj2 = null;
        switch (this.P) {
            case 0:
                Throwable th = (Throwable) obj;
                ((InterfaceC0139Bi0) this.Q).k(th);
                C6956pr2 c6956pr2 = (C6956pr2) this.R;
                ((C2053Tt) c6956pr2.R).h(th, false);
                do {
                    Object objA = LD.a(((C2053Tt) c6956pr2.R).r());
                    ug2 = UG2.a;
                    if (objA != null) {
                        ((InterfaceC0555Fi0) this.S).j(objA, th);
                        ug3 = ug2;
                    } else {
                        ug3 = null;
                    }
                } while (ug3 != null);
                return ug2;
            case 1:
                JSONObject jSONObject = (JSONObject) obj;
                jSONObject.put("name", (String) this.Q);
                jSONObject.put("entry", (String) this.R);
                JSONObject jSONObject2 = new JSONObject();
                for (Map.Entry entry : ((Map) this.S).entrySet()) {
                    jSONObject2.put((String) entry.getKey(), (String) entry.getValue());
                }
                jSONObject.put("files", jSONObject2);
                return UG2.a;
            case 2:
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                C5281jc2 c5281jc2 = (C5281jc2) this.Q;
                String str = ((C2608Zb2) this.R).a;
                synchronized (c5281jc2.e) {
                    List listG = c5281jc2.g();
                    Iterator it = listG.iterator();
                    int i2 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i2 = -1;
                        } else if (!AbstractC8011tn2.n(((C2608Zb2) it.next()).a, AbstractC5868ln2.s0(str).toString())) {
                            i2++;
                        }
                    }
                    int i3 = i2;
                    if (i3 >= 0) {
                        if (zBooleanValue) {
                            if (!listG.isEmpty()) {
                                Iterator it2 = listG.iterator();
                                while (it2.hasNext()) {
                                    if (((C2608Zb2) it2.next()).f && (i = i + 1) < 0) {
                                        AbstractC6820pM.p();
                                        throw null;
                                    }
                                }
                            }
                            if (i < 15) {
                                C2608Zb2 c2608Zb2 = (C2608Zb2) listG.get(i3);
                                listG.set(i3, new C2608Zb2(c2608Zb2.a, c2608Zb2.b, c2608Zb2.c, c2608Zb2.d, c2608Zb2.e, zBooleanValue));
                                c5281jc2.j(listG);
                            }
                        } else {
                            C2608Zb2 c2608Zb3 = (C2608Zb2) listG.get(i3);
                            listG.set(i3, new C2608Zb2(c2608Zb3.a, c2608Zb3.b, c2608Zb3.c, c2608Zb3.d, c2608Zb3.e, zBooleanValue));
                            c5281jc2.j(listG);
                        }
                    }
                }
                ((InterfaceC6123mk1) this.S).setValue(((C5281jc2) this.Q).a());
                return UG2.a;
            case 3:
                C5286jd2 c5286jd2 = (C5286jd2) obj;
                C4271fq c4271fq = (C4271fq) ((InterfaceC4539gq) this.Q);
                String str2 = c4271fq.c;
                C9403z01 c9403z01 = (C9403z01) this.R;
                int i4 = c9403z01.e;
                boolean z2 = c4271fq.a.c;
                String str3 = c9403z01.c;
                if (AbstractC8011tn2.o(str3)) {
                    str3 = c5286jd2.f;
                }
                String str4 = str3;
                String str5 = c9403z01.b;
                if (AbstractC8011tn2.o(str5)) {
                    str5 = c5286jd2.b;
                }
                return C5286jd2.a(c5286jd2, str5, null, null, null, str4, str2, false, i4, z2, (String) this.S, null, null, 0L, 28765);
            case 4:
                InetAddress host = ((NsdServiceInfo) obj).getHost();
                String hostAddress = host != null ? host.getHostAddress() : null;
                if (hostAddress != null) {
                    C0853Ie2 c0853Ie2 = (C0853Ie2) this.Q;
                    AbstractC5030if3.f(c0853Ie2.d, null, 0, new C8238ue2(c0853Ie2, hostAddress, (String) this.R, (C4682hN) ((InterfaceC4414gN) this.S), null), 3);
                }
                return UG2.a;
            case 5:
                AccessibilityNodeInfo accessibilityNodeInfo = (AccessibilityNodeInfo) obj;
                if (AbstractC2894ag3.b(accessibilityNodeInfo.getViewIdResourceName(), (String) this.Q)) {
                    ((MayaAccessibilityService) this.R).getClass();
                    z = AbstractC2894ag3.b(MayaAccessibilityService.e(accessibilityNodeInfo), (C9632zr) this.S);
                }
                return Boolean.valueOf(z);
            case 6:
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue2 = bool.booleanValue();
                ((InterfaceC6123mk1) this.S).setValue(bool);
                AbstractC6494o8.p(((C2528Yh2) this.Q).a, "daily_on", zBooleanValue2);
                Z03.j((Context) this.R);
                return UG2.a;
            case 7:
                AbstractC1440Nv2 abstractC1440Nv2 = (AbstractC1440Nv2) obj;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                C5498kQ1 c5498kQ1 = (C5498kQ1) this.Q;
                long j = jElapsedRealtime - c5498kQ1.O;
                C5230jQ1 c5230jQ1 = (C5230jQ1) this.R;
                if (j < 150) {
                    int i5 = c5230jQ1.O;
                    abstractC1440Nv2.getClass();
                    if (i5 == 0) {
                        abstractC1440Nv2.getClass();
                        abstractC1440Nv2.getClass();
                        if (0 == 0) {
                            c5498kQ1.O = jElapsedRealtime;
                            abstractC1440Nv2.getClass();
                            c5230jQ1.O = 0;
                            abstractC1440Nv2.getClass();
                            abstractC1440Nv2.getClass();
                            abstractC1440Nv2.getClass();
                            abstractC1440Nv2.getClass();
                            ((C3487cu2) this.S).d(new C5628ku2(0, 0, 0, 0L, 0L));
                        }
                    } else {
                        c5498kQ1.O = jElapsedRealtime;
                        abstractC1440Nv2.getClass();
                        c5230jQ1.O = 0;
                        abstractC1440Nv2.getClass();
                        abstractC1440Nv2.getClass();
                        abstractC1440Nv2.getClass();
                        abstractC1440Nv2.getClass();
                        ((C3487cu2) this.S).d(new C5628ku2(0, 0, 0, 0L, 0L));
                    }
                } else {
                    c5498kQ1.O = jElapsedRealtime;
                    abstractC1440Nv2.getClass();
                    c5230jQ1.O = 0;
                    abstractC1440Nv2.getClass();
                    abstractC1440Nv2.getClass();
                    abstractC1440Nv2.getClass();
                    abstractC1440Nv2.getClass();
                    ((C3487cu2) this.S).d(new C5628ku2(0, 0, 0, 0L, 0L));
                }
                return UG2.a;
            case 8:
                AbstractC1440Nv2 abstractC1440Nv3 = (AbstractC1440Nv2) obj;
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                C5498kQ1 c5498kQ2 = (C5498kQ1) this.Q;
                long j2 = jElapsedRealtime2 - c5498kQ2.O;
                C5230jQ1 c5230jQ2 = (C5230jQ1) this.R;
                if (j2 < 150) {
                    int i6 = c5230jQ2.O;
                    abstractC1440Nv3.getClass();
                    if (i6 == 0) {
                        abstractC1440Nv3.getClass();
                        abstractC1440Nv3.getClass();
                        if (0 == 0) {
                            c5498kQ2.O = jElapsedRealtime2;
                            abstractC1440Nv3.getClass();
                            c5230jQ2.O = 0;
                            abstractC1440Nv3.getClass();
                            abstractC1440Nv3.getClass();
                            abstractC1440Nv3.getClass();
                            abstractC1440Nv3.getClass();
                            ((C1852Ru2) this.S).d(new C2580Yu2(0, 0, 0, 0L, 0L));
                        }
                    } else {
                        c5498kQ2.O = jElapsedRealtime2;
                        abstractC1440Nv3.getClass();
                        c5230jQ2.O = 0;
                        abstractC1440Nv3.getClass();
                        abstractC1440Nv3.getClass();
                        abstractC1440Nv3.getClass();
                        abstractC1440Nv3.getClass();
                        ((C1852Ru2) this.S).d(new C2580Yu2(0, 0, 0, 0L, 0L));
                    }
                } else {
                    c5498kQ2.O = jElapsedRealtime2;
                    abstractC1440Nv3.getClass();
                    c5230jQ2.O = 0;
                    abstractC1440Nv3.getClass();
                    abstractC1440Nv3.getClass();
                    abstractC1440Nv3.getClass();
                    abstractC1440Nv3.getClass();
                    ((C1852Ru2) this.S).d(new C2580Yu2(0, 0, 0, 0L, 0L));
                }
                return UG2.a;
            case 9:
                Context context = (Context) this.R;
                C1625Pq c1625Pq = new C1625Pq(7, context, (C8322uy1) this.S);
                InterfaceC6289nN0 interfaceC6289nN0 = (InterfaceC6289nN0) this.Q;
                interfaceC6289nN0.f().a(c1625Pq);
                if (interfaceC6289nN0.f().d.a(EnumC3344cN0.S)) {
                    C2276Vw2 c2276Vw2 = C2276Vw2.a;
                    C2276Vw2.o(context, true);
                }
                return new C9406z1(interfaceC6289nN0, c1625Pq, context);
            case 10:
                AA2 aa2 = (AA2) ((C5766lQ1) this.S).O;
                C6775pA2 c6775pA2S = ((NY) this.R).s((List) obj);
                if (aa2 != null) {
                    aa2.a(null, c6775pA2S);
                }
                ((InterfaceC0139Bi0) this.Q).k(c6775pA2S);
                return UG2.a;
            case 11:
                C0417Dz2 c0417Dz2 = (C0417Dz2) obj;
                C0846Id c0846Id = (C0846Id) this.R;
                MA2 ma2A4 = ((NN0) c0846Id.a).a();
                C7192qj2 c7192qj3 = ma2A4 != null ? ma2A4.a : null;
                QN0 qn0 = (QN0) this.S;
                z = (qn0.a.h() & 1) != 0;
                Object obj2 = c0846Id.a;
                C7192qj2 c7192qj4 = (!z || (ma2A3 = ((NN0) obj2).a()) == null) ? null : ma2A3.b;
                ((LA2) this.Q).getClass();
                if (c7192qj3 != null && (c7192qj2C3 = c7192qj3.c(c7192qj4)) != null) {
                    c7192qj4 = c7192qj2C3;
                }
                C8322uy1 c8322uy1 = qn0.a;
                C7192qj2 c7192qj5 = ((c8322uy1.h() & 2) == 0 || (ma2A2 = ((NN0) obj2).a()) == null) ? null : ma2A2.c;
                if (c7192qj4 != null && (c7192qj2C2 = c7192qj4.c(c7192qj5)) != null) {
                    c7192qj5 = c7192qj2C2;
                }
                if ((4 & c8322uy1.h()) != 0 && (ma2A = ((NN0) obj2).a()) != null) {
                    c7192qj2 = ma2A.d;
                }
                if (c7192qj5 != null && (c7192qj2C = c7192qj5.c(c7192qj2)) != null) {
                    c7192qj2 = c7192qj2C;
                }
                if (c7192qj2 != null) {
                    c0417Dz2.a.a(c7192qj2, c0846Id.b, c0846Id.c);
                }
                return UG2.a;
            case 12:
                String str6 = (String) obj;
                return Boolean.valueOf(((C7326rE2) this.Q).r((C6523oE2) this.R, str6, AbstractC2894ag3.b(AbstractC5868ln2.s0(str6).toString(), (String) this.S) ? "joined" : "whole"));
            case TYPE_UINT32_VALUE:
                C8682wI2 c8682wI2 = (C8682wI2) this.Q;
                boolean zCanRequestPackageInstalls = c8682wI2.a.getPackageManager().canRequestPackageInstalls();
                StringBuilder sbB = AbstractC2868ab2.b("back from the install-apps page granted=", zCanRequestPackageInstalls ? "yes" : "no", " via=");
                sbB.append((String) this.R);
                c8682wI2.g(sbB.toString());
                if (zCanRequestPackageInstalls) {
                    c8682wI2.e((Context) this.S);
                }
                return UG2.a;
            case TYPE_ENUM_VALUE:
                String str7 = (String) obj;
                List list = T82.a;
                Boolean boolH = T82.h(str7, (R82) this.Q);
                if (boolH == null) {
                    boolH = (Boolean) this.R;
                }
                if (boolH != null && T82.b(str7, (R82) this.Q, boolH.booleanValue(), ((AJ2) this.S).c, C4133fJ2.b.get(), System.currentTimeMillis()) != 4) {
                    z = false;
                }
                return Boolean.valueOf(z);
            default:
                EnumC4104fC1 enumC4104fC1 = (EnumC4104fC1) obj;
                InterfaceC6123mk1 interfaceC6123mk1 = (InterfaceC6123mk1) this.R;
                if (enumC4104fC1 != ((EnumC4104fC1) interfaceC6123mk1.getValue())) {
                    ((C4961iP2) this.Q).d();
                    ((InterfaceC6123mk1) this.S).setValue(null);
                    interfaceC6123mk1.setValue(enumC4104fC1);
                }
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0317Da2(NY ny, InterfaceC0139Bi0 interfaceC0139Bi0, C5766lQ1 c5766lQ1) {
        super(1);
        this.P = 10;
        this.R = ny;
        this.Q = interfaceC0139Bi0;
        this.S = c5766lQ1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0317Da2(Object obj, Object obj2, Object obj3, int i) {
        super(1);
        this.P = i;
        this.Q = obj;
        this.R = obj2;
        this.S = obj3;
    }
}
