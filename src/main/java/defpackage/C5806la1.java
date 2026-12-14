package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;
import com.getmaya.android.R;
import com.google.crypto.tink.aead.internal.InsecureNonceXChaCha20;
import com.google.crypto.tink.subtle.Base64;
import java.io.File;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: renamed from: la1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5806la1 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Object Q;
    public final /* synthetic */ Object R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C5806la1(int i, Object obj, Object obj2) {
        super(0);
        this.P = i;
        this.Q = obj;
        this.R = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:156:0x041b  */
    /* JADX WARN: Code duplicated, block: B:157:0x041f  */
    /* JADX WARN: Code duplicated, block: B:181:0x00fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x00f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x00fa A[LOOP:0: B:43:0x00c2->B:53:0x00fa, LOOP_END] */
    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        C1496Oj2 c1496Oj2;
        FG2 fg2;
        Object nu1;
        long jC;
        FG2 fg3 = null;
        switch (this.P) {
            case 0:
                if (((C8890x5) this.Q) != null && ((C3816e8) this.R).f && (c1496Oj2 = C1496Oj2.u) != null) {
                    c1496Oj2.b();
                }
                return UG2.a;
            case 1:
                C8933xE1 c8933xE1 = C8933xE1.a;
                String strF = C8933xE1.f();
                String str = ((C5412k6) this.Q).k;
                for (FG2 fg4 : FG2.values()) {
                    if (AbstractC2894ag3.b(fg4.O, str)) {
                        fg3 = fg4;
                        if (fg3 == null) {
                            fg2 = FG2.CUTE;
                        } else {
                            fg2 = fg3;
                        }
                        Set set = P40.a;
                        C3937eb1 c3937eb1 = (C3937eb1) this.R;
                        QH0 qh0 = c3937eb1.M;
                        return new EG2(strF, fg2, P40.a(qh0.a, qh0.c), new Z91(c3937eb1, 19), C9557za1.W);
                    }
                }
                if (fg3 == null) {
                    fg2 = FG2.CUTE;
                } else {
                    fg2 = fg3;
                }
                Set set2 = P40.a;
                C3937eb1 c3937eb2 = (C3937eb1) this.R;
                QH0 qh1 = c3937eb2.M;
                return new EG2(strF, fg2, P40.a(qh1.a, qh1.c), new Z91(c3937eb2, 19), C9557za1.W);
            case 2:
                File file = AbstractC3806e6.a;
                PU1.f("MEMSEARCH fetch installed version=", ((C1887Sd1) this.Q).f((Context) this.R));
                C1750Qv0 c1750Qv0 = C7701se1.c;
                if (c1750Qv0 != null) {
                    c1750Qv0.r();
                }
                return UG2.a;
            case 3:
                C6343na2 c6343na2 = (C6343na2) this.Q;
                if (((Boolean) ((InterfaceC0139Bi0) c6343na2.c.d).k(EnumC6611oa2.Q)).booleanValue()) {
                    AbstractC5030if3.f((WU) this.R, null, 0, new C0864Ih1(c6343na2, null), 3);
                }
                return Boolean.TRUE;
            case 4:
                DateTimeFormatter dateTimeFormatter = AbstractC2331Wk1.a;
                ((InterfaceC6123mk1) this.R).setValue((AbstractC6978px0) this.Q);
                return UG2.a;
            case 5:
                ((C5398k30) this.Q).b.setValue((GY) this.R);
                return UG2.a;
            case 6:
                float fH = ((C8054ty1) this.R).h();
                return Float.valueOf(AbstractC9316yf3.h((((C5398k30) this.Q).a.s() - fH) / (0.0f - fH), 0.0f, 1.0f));
            case 7:
                return new C5398k30((EnumC5666l30) this.Q, (InterfaceC0139Bi0) this.R);
            case 8:
                try {
                    ((Context) this.Q).startActivity(new Intent("android.intent.action.VIEW", Uri.parse(((C8282uo1) this.R).g)).addFlags(268435456));
                    break;
                } catch (Throwable unused) {
                }
                return UG2.a;
            case 9:
                ((boolean[]) this.Q)[0] = true;
                ((InterfaceC0035Ai0) this.R).a();
                return UG2.a;
            case 10:
                ((InterfaceC6123mk1) this.Q).setValue(Boolean.FALSE);
                ((InterfaceC0035Ai0) ((InterfaceC2232Vl2) this.R).getValue()).a();
                return UG2.a;
            case 11:
                AbstractC3702dh3.b((Context) this.Q, ((C5627ku1) this.R).b);
                return UG2.a;
            case 12:
                ((InterfaceC0139Bi0) this.Q).k((C5359ju1) this.R);
                return UG2.a;
            case TYPE_UINT32_VALUE:
                ((InterfaceC0139Bi0) this.Q).k((EnumC3218bu0) this.R);
                return UG2.a;
            case TYPE_ENUM_VALUE:
                ((InterfaceC0139Bi0) this.Q).k((EnumC0400Dv1) this.R);
                return UG2.a;
            case TYPE_SFIXED32_VALUE:
                ((InterfaceC0139Bi0) this.Q).k((EnumC1543Ov1) this.R);
                return UG2.a;
            case 16:
                return U73.b(((C5970mA1) this.Q).a, "POST", "/files/" + ((C5766lQ1) this.R).O + "/complete", null, null, null, 28);
            case TYPE_SINT32_VALUE:
                return U73.b(((C5970mA1) this.Q).a, "POST", "/files", ((JSONObject) this.R).toString().getBytes(SD.a), "application/json", null, 16);
            case TYPE_SINT64_VALUE:
                UG2 ug2 = UG2.a;
                Context context = (Context) this.Q;
                KA1 ka1 = (KA1) this.R;
                try {
                    Intent intent = new Intent("android.intent.action.VIEW");
                    Uri uri = Uri.parse(ka1.n);
                    String str2 = ka1.e;
                    if (AbstractC8011tn2.o(str2)) {
                        str2 = "*/*";
                    }
                    context.startActivity(intent.setDataAndType(uri, str2).addFlags(268435457));
                    nu1 = ug2;
                } catch (Throwable th) {
                    nu1 = new NU1(th);
                }
                if (!(!(nu1 instanceof NU1))) {
                    Toast.makeText(context, AbstractC8765wc3.h(context, R.string.toolsui_pcwork_cant_open, new Object[0]), 0).show();
                }
                return ug2;
            case Base64.Encoder.LINE_GROUPS /* 19 */:
                ((C5732lI) this.Q).v = true;
                ((InterfaceC0035Ai0) this.R).a();
                return UG2.a;
            case 20:
                try {
                    ((Context) this.Q).startActivity(new Intent("android.intent.action.VIEW").setDataAndType((Uri) this.R, "image/*").addFlags(268435457));
                    break;
                } catch (Throwable unused2) {
                }
                return UG2.a;
            case 21:
                C5730lH1 c5730lH1 = (C5730lH1) this.Q;
                C5998mH1 c5998mH1 = (C5998mH1) c5730lH1.d.getValue();
                ArrayList arrayList = new ArrayList();
                Iterator it = c5998mH1.d.iterator();
                while (true) {
                    boolean zHasNext = it.hasNext();
                    XI1 xi1 = (XI1) this.R;
                    String str3 = xi1.a;
                    if (!zHasNext) {
                        ArrayList arrayListD0 = AbstractC6552oM.d0(xi1, arrayList);
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj : c5998mH1.b) {
                            if (!AbstractC2894ag3.b(((C3971ei0) obj).a, str3)) {
                                arrayList2.add(obj);
                            }
                        }
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj2 : c5998mH1.c) {
                            if (!AbstractC2894ag3.b(((C5042ii0) obj2).a, str3)) {
                                arrayList3.add(obj2);
                            }
                        }
                        c5730lH1.M(C5998mH1.a(c5998mH1, null, arrayList2, arrayList3, arrayListD0, null, 17), false);
                        return UG2.a;
                    }
                    Object next = it.next();
                    if (!AbstractC2894ag3.b(((XI1) next).a, str3)) {
                        arrayList.add(next);
                    }
                }
                break;
            case 22:
                List list = KH1.a;
                JSONObject jSONObjectOptJSONObject = ((QF1) ((SF1) this.Q)).a.optJSONObject("room");
                FW1 fw1Q = jSONObjectOptJSONObject != null ? KH1.q(jSONObjectOptJSONObject) : null;
                if (fw1Q != null) {
                    ((C5730lH1) this.R).f(new EH1(fw1Q));
                }
                return UG2.a;
            case 23:
                C5730lH1 c5730lH2 = (C5730lH1) this.Q;
                C5998mH1 c5998mH1A = (C5998mH1) c5730lH2.d.getValue();
                String str4 = ((OH1) ((AbstractC5016ic3) this.R)).a;
                XI1 xi2 = c5998mH1A.a;
                if (xi2 != null) {
                    c5998mH1A = C5998mH1.a(c5998mH1A, new XI1(xi2.a, str4), null, null, null, null, 30);
                }
                c5730lH2.M(c5998mH1A, false);
                return UG2.a;
            case InsecureNonceXChaCha20.NONCE_SIZE_IN_BYTES /* 24 */:
                return new File(((Context) this.Q).getApplicationContext().getFilesDir(), "datastore/".concat(((C2798aK1) this.R).a.concat(".preferences_pb")));
            case 25:
                C5319jk1 c5319jk1 = (C5319jk1) this.Q;
                Object[] objArr = c5319jk1.b;
                long[] jArr = c5319jk1.a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i = 0;
                    while (true) {
                        long j = jArr[i];
                        if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i2 = 8 - ((~(i - length)) >>> 31);
                            for (int i3 = 0; i3 < i2; i3++) {
                                if ((255 & j) < 128) {
                                    ((C8979xQ) this.R).A(objArr[(i << 3) + i3]);
                                }
                                j >>= 8;
                            }
                            if (i2 == 8) {
                                if (i != length) {
                                    i++;
                                }
                            }
                        } else if (i != length) {
                            i++;
                        }
                    }
                }
                return UG2.a;
            case 26:
                C6298nP1 c6298nP1 = (C6298nP1) this.Q;
                if (c6298nP1 != null) {
                    return c6298nP1;
                }
                InterfaceC7876tI0 interfaceC7876tI0 = (InterfaceC7876tI0) this.R;
                if (!interfaceC7876tI0.J()) {
                    interfaceC7876tI0 = null;
                }
                if (interfaceC7876tI0 != null) {
                    return Mf3.b(0L, Mf3.d(interfaceC7876tI0.S()));
                }
                return null;
            case 27:
                long j2 = ((C3568dC0) ((InterfaceC6123mk1) this.R).getValue()).a;
                C7811t32 c7811t32 = (C7811t32) this.Q;
                R22 r22E = c7811t32.e();
                long j3 = 9205357640488583168L;
                if (r22E != null) {
                    EnumC5338jp0 enumC5338jp0C = c7811t32.c();
                    int i4 = enumC5338jp0C == null ? -1 : AbstractC8079u32.a[enumC5338jp0C.ordinal()];
                    if (i4 != -1) {
                        if (i4 == 1) {
                            jC = AbstractC8363v63.c(c7811t32, j2, r22E.a);
                        } else {
                            if (i4 != 2) {
                                if (i4 != 3) {
                                    throw new C6288nN();
                                }
                                throw new IllegalStateException("SelectionContainer does not support cursor".toString());
                            }
                            jC = AbstractC8363v63.c(c7811t32, j2, r22E.b);
                        }
                        j3 = jC;
                    }
                }
                return new C1935Sp1(j3);
            case 28:
                ((InterfaceC0139Bi0) this.Q).k((H52) this.R);
                return UG2.a;
            default:
                float f = AbstractC5693l82.a;
                ((InterfaceC6123mk1) this.Q).setValue("");
                try {
                    ((C0335Df0) this.R).b();
                    break;
                } catch (Throwable unused3) {
                }
                return UG2.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5806la1(NM nm, Context context, C8282uo1 c8282uo1) {
        super(0);
        this.P = 8;
        this.Q = context;
        this.R = c8282uo1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5806la1(InterfaceC0139Bi0 interfaceC0139Bi0) {
        super(0);
        this.P = 7;
        this.Q = EnumC5666l30.O;
        this.R = interfaceC0139Bi0;
    }
}
