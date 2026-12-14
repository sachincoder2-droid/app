package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import com.getmaya.android.R;
import com.getmaya.android.social.SocialAlarmReceiver;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;

/* JADX INFO: renamed from: sh2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7717sh2 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public C5625ku S;
    public C1696Qh2 T;
    public EnumC3647dW U;
    public Object V;
    public ArrayList W;
    public int X;
    public final /* synthetic */ int Y;
    public final /* synthetic */ C2528Yh2 Z;
    public final /* synthetic */ SocialAlarmReceiver a0;
    public final /* synthetic */ Context b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7717sh2(int i, C2528Yh2 c2528Yh2, SocialAlarmReceiver socialAlarmReceiver, Context context, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.Y = i;
        this.Z = c2528Yh2;
        this.a0 = socialAlarmReceiver;
        this.b0 = context;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C7717sh2) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C7717sh2(this.Y, this.Z, this.a0, this.b0, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:122:0x0262 A[Catch: Exception -> 0x026a, TryCatch #2 {Exception -> 0x026a, blocks: (B:120:0x025d, B:122:0x0262, B:127:0x026f, B:129:0x0287), top: B:163:0x025d }] */
    /* JADX WARN: Code duplicated, block: B:125:0x026c  */
    /* JADX WARN: Code duplicated, block: B:127:0x026f A[Catch: Exception -> 0x026a, TryCatch #2 {Exception -> 0x026a, blocks: (B:120:0x025d, B:122:0x0262, B:127:0x026f, B:129:0x0287), top: B:163:0x025d }] */
    /* JADX WARN: Code duplicated, block: B:129:0x0287 A[Catch: Exception -> 0x026a, TRY_LEAVE, TryCatch #2 {Exception -> 0x026a, blocks: (B:120:0x025d, B:122:0x0262, B:127:0x026f, B:129:0x0287), top: B:163:0x025d }] */
    /* JADX WARN: Code duplicated, block: B:134:0x029c A[PHI: r18 r19
  0x029c: PHI (r18v3 java.lang.String) = (r18v2 java.lang.String), (r18v5 java.lang.String), (r18v5 java.lang.String) binds: [B:133:0x0291, B:126:0x026d, B:128:0x0285] A[DONT_GENERATE, DONT_INLINE]
  0x029c: PHI (r19v4 ??) = (r19v3 ??), (r19v9 ??), (r19v9 ??) binds: [B:133:0x0291, B:126:0x026d, B:128:0x0285] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:136:0x029f  */
    /* JADX WARN: Code duplicated, block: B:138:0x02a5  */
    /* JADX WARN: Code duplicated, block: B:141:0x02ce  */
    /* JADX WARN: Code duplicated, block: B:147:0x02f2 A[LOOP:4: B:145:0x02ec->B:147:0x02f2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:151:0x031c  */
    /* JADX WARN: Code duplicated, block: B:154:0x0383 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:176:0x0170 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:178:0x0155 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x02dd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:0x02c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:25:0x007f  */
    /* JADX WARN: Code duplicated, block: B:32:0x0091  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ce A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:36:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:39:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:42:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:44:0x00fe  */
    /* JADX WARN: Code duplicated, block: B:45:0x0104  */
    /* JADX WARN: Code duplicated, block: B:48:0x0119 A[LOOP:1: B:46:0x0113->B:48:0x0119, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:51:0x0132  */
    /* JADX WARN: Code duplicated, block: B:52:0x0137  */
    /* JADX WARN: Code duplicated, block: B:57:0x015b  */
    /* JADX WARN: Code duplicated, block: B:62:0x017e  */
    /* JADX WARN: Code duplicated, block: B:63:0x0180  */
    /* JADX WARN: Code duplicated, block: B:66:0x018b  */
    /* JADX WARN: Code duplicated, block: B:69:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:74:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:75:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:77:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:80:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:94:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:97:0x0202  */
    /* JADX WARN: Instruction removed from duplicated block: B:94:0x01f5, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v23, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r19v0, types: [dW] */
    /* JADX WARN: Type inference failed for: r19v12 */
    /* JADX WARN: Type inference failed for: r19v13 */
    /* JADX WARN: Type inference failed for: r19v14 */
    /* JADX WARN: Type inference failed for: r19v15 */
    /* JADX WARN: Type inference failed for: r19v16 */
    /* JADX WARN: Type inference failed for: r19v17 */
    /* JADX WARN: Type inference failed for: r19v18 */
    /* JADX WARN: Type inference failed for: r19v19 */
    /* JADX WARN: Type inference failed for: r19v2 */
    /* JADX WARN: Type inference failed for: r19v3 */
    /* JADX WARN: Type inference failed for: r19v4 */
    /* JADX WARN: Type inference failed for: r19v5 */
    /* JADX WARN: Type inference failed for: r19v6 */
    /* JADX WARN: Type inference failed for: r19v7 */
    /* JADX WARN: Type inference failed for: r19v8 */
    /* JADX WARN: Type inference failed for: r19v9 */
    /* JADX WARN: Type inference failed for: r2v16, types: [java.lang.String] */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Object objQ;
        C5625ku c5625ku;
        Object objQ2;
        C1696Qh2 c1696Qh2F;
        EnumC3647dW enumC3647dW;
        List listA;
        ArrayList arrayList;
        ?? r19;
        Object objQ3;
        C5625ku c5625ku2;
        EnumC3647dW enumC3647dW2;
        C1696Qh2 c1696Qh2;
        List list;
        String str;
        ArrayList arrayList2;
        String str2;
        String str3;
        String str4;
        ?? r110;
        Uri uri;
        ?? r111;
        JSONArray jSONArray;
        ArrayList arrayList3;
        Iterator it;
        Context context;
        String strH;
        String strP0;
        byte[] byteArray;
        String strO;
        String str5;
        ArrayList arrayList4;
        Iterator it2;
        ArrayList arrayList5;
        Iterator it3;
        Object next;
        double dDoubleValue;
        Object next2;
        double dDoubleValue2;
        C5911ly1 c5911ly1;
        String str6;
        String str7;
        Iterator it4;
        double dA;
        Double dValueOf;
        double dDoubleValue3;
        XU xu = XU.O;
        int i = this.X;
        UG2 ug2 = UG2.a;
        SocialAlarmReceiver socialAlarmReceiver = this.a0;
        Context context2 = this.b0;
        C2528Yh2 c2528Yh2 = this.Z;
        int i2 = this.Y;
        if (i != 0) {
            if (i == 1) {
                Gg3.i(obj);
                objQ = obj;
            } else {
                if (i == 2) {
                    c5625ku = this.S;
                    Gg3.i(obj);
                    objQ2 = obj;
                    c1696Qh2F = (C1696Qh2) objQ2;
                    if (c1696Qh2F == null) {
                        c1696Qh2F = C1800Rh2.d;
                    }
                    List list2 = AbstractC3914eW.a;
                    if (c5625ku != null && Math.floorMod(i2, 7) % 2 == 1) {
                        enumC3647dW = EnumC3647dW.SHAYARI;
                    } else {
                        enumC3647dW = EnumC3647dW.LINE;
                    }
                    listA = c2528Yh2.a();
                    arrayList = new ArrayList();
                    r19 = enumC3647dW;
                    C7182qh2 c7182qh2 = new C7182qh2(this.a0, this.b0, c1696Qh2F, r19, this.Y, listA, arrayList, null);
                    this.S = c5625ku;
                    this.T = c1696Qh2F;
                    this.U = enumC3647dW;
                    this.V = listA;
                    this.W = arrayList;
                    this.X = 3;
                    objQ3 = AbstractC6885pb3.q(90000L, c7182qh2, this);
                    if (objQ3 == xu) {
                        return xu;
                    }
                    c5625ku2 = c5625ku;
                    enumC3647dW2 = enumC3647dW;
                    c1696Qh2 = c1696Qh2F;
                    list = listA;
                    str = (String) objQ3;
                    if (str == null) {
                        List list3 = AbstractC3914eW.a;
                        arrayList4 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
                        it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            str7 = (String) it2.next();
                            it4 = list.iterator();
                            if (it4.hasNext()) {
                                dA = AbstractC3914eW.a(str7, (String) it4.next());
                                while (it4.hasNext()) {
                                    dA = Math.max(dA, AbstractC3914eW.a(str7, (String) it4.next()));
                                    it4 = it4;
                                }
                                dValueOf = Double.valueOf(dA);
                            } else {
                                dValueOf = null;
                            }
                            if (dValueOf != null) {
                                dDoubleValue3 = dValueOf.doubleValue();
                            } else {
                                dDoubleValue3 = 0.0d;
                            }
                            arrayList4.add(new C5911ly1(str7, Double.valueOf(dDoubleValue3)));
                            it2 = it2;
                            arrayList = arrayList;
                        }
                        arrayList2 = arrayList;
                        arrayList5 = new ArrayList();
                        for (Object obj2 : arrayList4) {
                            if (((Number) ((C5911ly1) obj2).P).doubleValue() < 1.0d) {
                                arrayList5.add(obj2);
                            }
                        }
                        it3 = arrayList5.iterator();
                        if (it3.hasNext()) {
                            next = it3.next();
                            if (it3.hasNext()) {
                                dDoubleValue = ((Number) ((C5911ly1) next).P).doubleValue();
                                do {
                                    next2 = it3.next();
                                    dDoubleValue2 = ((Number) ((C5911ly1) next2).P).doubleValue();
                                    if (Double.compare(dDoubleValue, dDoubleValue2) > 0) {
                                        next = next2;
                                        dDoubleValue = dDoubleValue2;
                                    }
                                } while (it3.hasNext());
                            }
                        } else {
                            next = null;
                        }
                        c5911ly1 = (C5911ly1) next;
                        if (c5911ly1 != null) {
                            str6 = (String) c5911ly1.O;
                        } else {
                            str6 = null;
                        }
                        str2 = str6;
                    } else {
                        arrayList2 = arrayList;
                        str2 = str;
                    }
                    if (str2 != null) {
                    }
                    File file = AbstractC3806e6.a;
                    String str8 = c1696Qh2.a;
                    String str9 = enumC3647dW2.O;
                    int size = arrayList2.size();
                    int size2 = list.size();
                    StringBuilder sbN = AbstractC0094Ax.n("SOCIAL daily: no quote (", str8, " ", str9, " tries=");
                    sbN.append(size);
                    sbN.append(" used=");
                    sbN.append(size2);
                    sbN.append(")");
                    AbstractC3806e6.c(sbN.toString());
                    return ug2;
                }
                if (i == 3) {
                    ArrayList arrayList6 = this.W;
                    list = (List) this.V;
                    enumC3647dW2 = this.U;
                    c1696Qh2 = this.T;
                    c5625ku2 = this.S;
                    Gg3.i(obj);
                    objQ3 = obj;
                    arrayList = arrayList6;
                    str = (String) objQ3;
                    if (str == null) {
                        List list4 = AbstractC3914eW.a;
                        arrayList4 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
                        it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            str7 = (String) it2.next();
                            it4 = list.iterator();
                            if (it4.hasNext()) {
                                dValueOf = null;
                            } else {
                                dA = AbstractC3914eW.a(str7, (String) it4.next());
                                while (it4.hasNext()) {
                                    dA = Math.max(dA, AbstractC3914eW.a(str7, (String) it4.next()));
                                    it4 = it4;
                                }
                                dValueOf = Double.valueOf(dA);
                            }
                            if (dValueOf != null) {
                                dDoubleValue3 = dValueOf.doubleValue();
                            } else {
                                dDoubleValue3 = 0.0d;
                            }
                            arrayList4.add(new C5911ly1(str7, Double.valueOf(dDoubleValue3)));
                            it2 = it2;
                            arrayList = arrayList;
                        }
                        arrayList2 = arrayList;
                        arrayList5 = new ArrayList();
                        while (r0.hasNext()) {
                            if (((Number) ((C5911ly1) obj2).P).doubleValue() < 1.0d) {
                                arrayList5.add(obj2);
                            }
                        }
                        it3 = arrayList5.iterator();
                        if (it3.hasNext()) {
                            next = null;
                        } else {
                            next = it3.next();
                            if (it3.hasNext()) {
                                dDoubleValue = ((Number) ((C5911ly1) next).P).doubleValue();
                                do {
                                    next2 = it3.next();
                                    dDoubleValue2 = ((Number) ((C5911ly1) next2).P).doubleValue();
                                    if (Double.compare(dDoubleValue, dDoubleValue2) > 0) {
                                        next = next2;
                                        dDoubleValue = dDoubleValue2;
                                    }
                                } while (it3.hasNext());
                            }
                        }
                        c5911ly1 = (C5911ly1) next;
                        if (c5911ly1 != null) {
                            str6 = (String) c5911ly1.O;
                        } else {
                            str6 = null;
                        }
                        str2 = str6;
                    } else {
                        arrayList2 = arrayList;
                        str2 = str;
                    }
                    if (str2 != null || AbstractC8011tn2.o(str2)) {
                        File file2 = AbstractC3806e6.a;
                        String str10 = c1696Qh2.a;
                        String str11 = enumC3647dW2.O;
                        int size3 = arrayList2.size();
                        int size4 = list.size();
                        StringBuilder sbN2 = AbstractC0094Ax.n("SOCIAL daily: no quote (", str10, " ", str11, " tries=");
                        sbN2.append(size3);
                        sbN2.append(" used=");
                        sbN2.append(size4);
                        sbN2.append(")");
                        AbstractC3806e6.c(sbN2.toString());
                        return ug2;
                    }
                    Context context3 = this.b0;
                    if (c5625ku2 == null || (str5 = c5625ku2.k) == null) {
                        String string = c2528Yh2.a.getString("handle", "");
                        str3 = string != null ? string : "";
                    } else {
                        if (!(!AbstractC8011tn2.o(str5))) {
                            str5 = null;
                        }
                        if (str5 == null) {
                            String string2 = c2528Yh2.a.getString("handle", "");
                            str3 = string2 != null ? string2 : "";
                        } else {
                            str3 = str5;
                        }
                    }
                    C3639dU c3639dU = SocialAlarmReceiver.a;
                    socialAlarmReceiver.getClass();
                    try {
                        C2296Wb2 c2296Wb2 = C5910ly0.b;
                        Bitmap bitmapA = GN1.a(GN1.a, context3, null, str2, null, str3, FN1.GRADIENT, c2296Wb2, 0.0f, 136);
                        str4 = ")";
                        try {
                            try {
                                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream((bitmapA.getWidth() * bitmapA.getHeight()) / 4);
                                try {
                                    r19 = " used=";
                                    try {
                                        bitmapA.compress(Bitmap.CompressFormat.JPEG, 92, byteArrayOutputStream);
                                        byteArray = byteArrayOutputStream.toByteArray();
                                        AbstractC8254uh3.a(byteArrayOutputStream, null);
                                        r110 = r19;
                                    } catch (Throwable th) {
                                        th = th;
                                        Throwable th2 = th;
                                        try {
                                            throw th2;
                                        } catch (Throwable th3) {
                                            AbstractC8254uh3.a(byteArrayOutputStream, th2);
                                            throw th3;
                                        }
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    r19 = " used=";
                                }
                            } catch (Throwable unused) {
                                byteArray = null;
                                r110 = r19;
                                bitmapA.recycle();
                                if (byteArray != null) {
                                    strO = C7191qj1.O(context3, "daily_quote", byteArray, null);
                                } else {
                                    strO = null;
                                }
                                if (strO != null) {
                                    C6446ny0.a.b(strO, "aaj ka quote: ".concat(AbstractC5868ln2.p0(50, str2)), c2296Wb2);
                                    if (AbstractC8011tn2.u(strO, "content://", false)) {
                                        uri = Uri.parse(strO);
                                        r111 = r110;
                                    } else {
                                        uri = null;
                                        r111 = r110;
                                    }
                                } else {
                                    uri = null;
                                    r111 = r110;
                                }
                                if (uri == null) {
                                    AbstractC3806e6.c("SOCIAL daily: poster render failed");
                                    return ug2;
                                }
                                c2528Yh2.getClass();
                                jSONArray = new JSONArray();
                                List list5 = AbstractC3914eW.a;
                                ArrayList arrayListD0 = AbstractC6552oM.d0(AbstractC5868ln2.s0(str2).toString(), c2528Yh2.a());
                                arrayList3 = new ArrayList();
                                for (Object obj3 : arrayListD0) {
                                    if (!AbstractC8011tn2.o((String) obj3)) {
                                        arrayList3.add(obj3);
                                    }
                                }
                                it = AbstractC6552oM.m0(40, arrayList3).iterator();
                                while (it.hasNext()) {
                                    jSONArray.put((String) it.next());
                                }
                                c2528Yh2.a.edit().putString("daily_lines_json", jSONArray.toString()).apply();
                                File file3 = AbstractC3806e6.a;
                                String str12 = c1696Qh2.a;
                                String str13 = enumC3647dW2.O;
                                int size5 = arrayList2.size();
                                boolean z = str != null;
                                int size6 = list.size();
                                ?? N = AbstractC0094Ax.n("SOCIAL daily ready (", str12, " ", str13, " tries=");
                                N.append(size5);
                                N.append(" fresh=");
                                N.append(z);
                                N.append(r111);
                                N.append(size6);
                                N.append(str4);
                                AbstractC3806e6.c(N.toString());
                                context = this.b0;
                                strH = AbstractC8765wc3.h(context, R.string.system_social_quote_ready, new Object[0]);
                                strP0 = AbstractC5868ln2.p0(90, AbstractC8011tn2.r(str2, "\n", " ", false));
                                this.S = null;
                                this.T = null;
                                this.U = null;
                                this.V = null;
                                this.W = null;
                                this.X = 4;
                                if (SocialAlarmReceiver.a(this.a0, context, this.Z, uri, 1, "", strH, strP0, 90201, this) == xu) {
                                    return xu;
                                }
                                return ug2;
                            }
                        } catch (Throwable unused2) {
                            r19 = " used=";
                            byteArray = null;
                            r110 = r19;
                        }
                        try {
                            bitmapA.recycle();
                            if (byteArray != null) {
                                strO = C7191qj1.O(context3, "daily_quote", byteArray, null);
                            } else {
                                strO = null;
                            }
                            if (strO != null) {
                                C6446ny0.a.b(strO, "aaj ka quote: ".concat(AbstractC5868ln2.p0(50, str2)), c2296Wb2);
                                if (AbstractC8011tn2.u(strO, "content://", false)) {
                                    uri = Uri.parse(strO);
                                    r111 = r110;
                                } else {
                                    uri = null;
                                    r111 = r110;
                                }
                            } else {
                                uri = null;
                                r111 = r110;
                            }
                        } catch (Exception e) {
                            e = e;
                            r110 = r110;
                            File file4 = AbstractC3806e6.a;
                            PU1.f("SOCIAL poster failed: ", e.getMessage());
                        }
                    } catch (Exception e2) {
                        e = e2;
                        str4 = ")";
                        r110 = " used=";
                    }
                    if (uri == null) {
                        AbstractC3806e6.c("SOCIAL daily: poster render failed");
                        return ug2;
                    }
                    c2528Yh2.getClass();
                    jSONArray = new JSONArray();
                    List list6 = AbstractC3914eW.a;
                    ArrayList arrayListD1 = AbstractC6552oM.d0(AbstractC5868ln2.s0(str2).toString(), c2528Yh2.a());
                    arrayList3 = new ArrayList();
                    while (r2.hasNext()) {
                        if (!AbstractC8011tn2.o((String) obj3)) {
                            arrayList3.add(obj3);
                        }
                    }
                    it = AbstractC6552oM.m0(40, arrayList3).iterator();
                    while (it.hasNext()) {
                        jSONArray.put((String) it.next());
                    }
                    c2528Yh2.a.edit().putString("daily_lines_json", jSONArray.toString()).apply();
                    File file5 = AbstractC3806e6.a;
                    String str14 = c1696Qh2.a;
                    String str15 = enumC3647dW2.O;
                    int size7 = arrayList2.size();
                    if (str != null) {
                    }
                    int size8 = list.size();
                    ?? N2 = AbstractC0094Ax.n("SOCIAL daily ready (", str14, " ", str15, " tries=");
                    N2.append(size7);
                    N2.append(" fresh=");
                    N2.append(z);
                    N2.append(r111);
                    N2.append(size8);
                    N2.append(str4);
                    AbstractC3806e6.c(N2.toString());
                    context = this.b0;
                    strH = AbstractC8765wc3.h(context, R.string.system_social_quote_ready, new Object[0]);
                    strP0 = AbstractC5868ln2.p0(90, AbstractC8011tn2.r(str2, "\n", " ", false));
                    this.S = null;
                    this.T = null;
                    this.U = null;
                    this.V = null;
                    this.W = null;
                    this.X = 4;
                    if (SocialAlarmReceiver.a(this.a0, context, this.Z, uri, 1, "", strH, strP0, 90201, this) == xu) {
                        return xu;
                    }
                } else {
                    if (i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Gg3.i(obj);
                }
            }
            return ug2;
        }
        Gg3.i(obj);
        C6914ph2 c6914ph2 = new C6914ph2(context2, null);
        this.X = 1;
        objQ = AbstractC6885pb3.q(90000L, c6914ph2, this);
        if (objQ == xu) {
            return xu;
        }
        c5625ku = (C5625ku) objQ;
        if (c5625ku != null) {
            c1696Qh2F = AbstractC6637of3.f(c5625ku, i2);
        } else {
            C7449rh2 c7449rh2 = new C7449rh2(socialAlarmReceiver, context2, i2, null);
            this.S = c5625ku;
            this.X = 2;
            objQ2 = AbstractC6885pb3.q(90000L, c7449rh2, this);
            if (objQ2 == xu) {
                return xu;
            }
            c1696Qh2F = (C1696Qh2) objQ2;
            if (c1696Qh2F == null) {
                c1696Qh2F = C1800Rh2.d;
            }
        }
        List list7 = AbstractC3914eW.a;
        if (c5625ku != null) {
            enumC3647dW = EnumC3647dW.LINE;
        } else {
            enumC3647dW = EnumC3647dW.SHAYARI;
        }
        listA = c2528Yh2.a();
        arrayList = new ArrayList();
        r19 = enumC3647dW;
        C7182qh2 c7182qh3 = new C7182qh2(this.a0, this.b0, c1696Qh2F, r19, this.Y, listA, arrayList, null);
        this.S = c5625ku;
        this.T = c1696Qh2F;
        this.U = enumC3647dW;
        this.V = listA;
        this.W = arrayList;
        this.X = 3;
        objQ3 = AbstractC6885pb3.q(90000L, c7182qh3, this);
        if (objQ3 == xu) {
            return xu;
        }
        c5625ku2 = c5625ku;
        enumC3647dW2 = enumC3647dW;
        c1696Qh2 = c1696Qh2F;
        list = listA;
        str = (String) objQ3;
        if (str == null) {
            List list8 = AbstractC3914eW.a;
            arrayList4 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
            it2 = arrayList.iterator();
            while (it2.hasNext()) {
                str7 = (String) it2.next();
                it4 = list.iterator();
                if (it4.hasNext()) {
                    dValueOf = null;
                } else {
                    dA = AbstractC3914eW.a(str7, (String) it4.next());
                    while (it4.hasNext()) {
                        dA = Math.max(dA, AbstractC3914eW.a(str7, (String) it4.next()));
                        it4 = it4;
                    }
                    dValueOf = Double.valueOf(dA);
                }
                if (dValueOf != null) {
                    dDoubleValue3 = dValueOf.doubleValue();
                } else {
                    dDoubleValue3 = 0.0d;
                }
                arrayList4.add(new C5911ly1(str7, Double.valueOf(dDoubleValue3)));
                it2 = it2;
                arrayList = arrayList;
            }
            arrayList2 = arrayList;
            arrayList5 = new ArrayList();
            while (r0.hasNext()) {
                if (((Number) ((C5911ly1) obj2).P).doubleValue() < 1.0d) {
                    arrayList5.add(obj2);
                }
            }
            it3 = arrayList5.iterator();
            if (it3.hasNext()) {
                next = null;
            } else {
                next = it3.next();
                if (it3.hasNext()) {
                    dDoubleValue = ((Number) ((C5911ly1) next).P).doubleValue();
                    do {
                        next2 = it3.next();
                        dDoubleValue2 = ((Number) ((C5911ly1) next2).P).doubleValue();
                        if (Double.compare(dDoubleValue, dDoubleValue2) > 0) {
                            next = next2;
                            dDoubleValue = dDoubleValue2;
                        }
                    } while (it3.hasNext());
                }
            }
            c5911ly1 = (C5911ly1) next;
            if (c5911ly1 != null) {
                str6 = (String) c5911ly1.O;
            } else {
                str6 = null;
            }
            str2 = str6;
        } else {
            arrayList2 = arrayList;
            str2 = str;
        }
        if (str2 != null) {
        }
        File file6 = AbstractC3806e6.a;
        String str16 = c1696Qh2.a;
        String str17 = enumC3647dW2.O;
        int size9 = arrayList2.size();
        int size10 = list.size();
        StringBuilder sbN3 = AbstractC0094Ax.n("SOCIAL daily: no quote (", str16, " ", str17, " tries=");
        sbN3.append(size9);
        sbN3.append(" used=");
        sbN3.append(size10);
        sbN3.append(")");
        AbstractC3806e6.c(sbN3.toString());
        return ug2;
    }
}
