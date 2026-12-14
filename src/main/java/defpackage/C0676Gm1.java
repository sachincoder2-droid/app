package defpackage;

import android.content.Context;
import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: Gm1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0676Gm1 implements InterfaceC3035bC2 {
    public final InterfaceC0139Bi0 a;
    public final InterfaceC0035Ai0 b;
    public final Context c;
    public final C6624od0 d;
    public final List e;

    public C0676Gm1(Context context, C7835t81 c7835t81, C8428vM0 c8428vM0) {
        this.a = c7835t81;
        this.b = c8428vM0;
        Context applicationContext = context.getApplicationContext();
        this.c = applicationContext;
        this.d = new C6624od0(applicationContext);
        this.e = Collections.singletonList("nearby_send");
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.e;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:104:0x01bf  */
    /* JADX WARN: Code duplicated, block: B:106:0x01c4  */
    /* JADX WARN: Code duplicated, block: B:109:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:111:0x01d1  */
    /* JADX WARN: Code duplicated, block: B:113:0x01d5  */
    /* JADX WARN: Code duplicated, block: B:115:0x01d9  */
    /* JADX WARN: Code duplicated, block: B:118:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:121:0x0219  */
    /* JADX WARN: Code duplicated, block: B:123:0x0221  */
    /* JADX WARN: Code duplicated, block: B:125:0x024a  */
    /* JADX WARN: Code duplicated, block: B:126:0x0254  */
    /* JADX WARN: Code duplicated, block: B:128:0x0262 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:129:0x0263  */
    /* JADX WARN: Code duplicated, block: B:132:0x026e  */
    /* JADX WARN: Code duplicated, block: B:134:0x0276  */
    /* JADX WARN: Code duplicated, block: B:136:0x0297 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:137:0x0298  */
    /* JADX WARN: Code duplicated, block: B:139:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:141:0x02b0  */
    /* JADX WARN: Code duplicated, block: B:143:0x02c4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:144:0x02c5 A[PHI: r3
  0x02c5: PHI (r3v46 java.lang.Object) = (r3v41 java.lang.Object), (r3v1 java.lang.Object) binds: [B:142:0x02c2, B:20:0x0059] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /* JADX WARN: Code duplicated, block: B:145:0x02c6  */
    /* JADX WARN: Code duplicated, block: B:147:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:150:0x02ed  */
    /* JADX WARN: Code duplicated, block: B:152:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:154:0x02f7  */
    /* JADX WARN: Code duplicated, block: B:156:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:158:0x0300  */
    /* JADX WARN: Code duplicated, block: B:160:0x0306  */
    /* JADX WARN: Code duplicated, block: B:167:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:79:0x0174  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:82:0x017d  */
    /* JADX WARN: Code duplicated, block: B:83:0x0183  */
    /* JADX WARN: Code duplicated, block: B:86:0x018b  */
    /* JADX WARN: Code duplicated, block: B:87:0x0192  */
    /* JADX WARN: Code duplicated, block: B:97:0x01b0  */
    /* JADX WARN: Instruction removed from duplicated block: B:118:0x01f6, please report this as an issue */
    /* JADX WARN: Instruction removed from duplicated block: B:147:0x02cc, please report this as an issue */
    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C0364Dm1 c0364Dm1;
        EnumC9346ym1 enumC9346ym1;
        C0676Gm1 c0676Gm1;
        String string;
        AbstractC0493Es2 abstractC0493Es2;
        C0676Gm1 c0676Gm2;
        JSONObject jSONObject2;
        AbstractC0493Es2 abstractC0493Es3;
        Object nu1;
        JSONObject jSONObject3;
        AbstractC0493Es2 abstractC0493Es4;
        C0676Gm1 c0676Gm3;
        boolean z;
        AbstractC0260Cm1 c0156Bm1;
        String str2;
        C0052Am1 c0052Am1;
        String str3;
        C6624od0 c6624od0;
        String strOptString;
        String strOptString2;
        Object objH;
        AbstractC0260Cm1 abstractC0260Cm1;
        JSONObject jSONObjectR;
        AbstractC0493Es2 abstractC0493Es5;
        Object obj;
        AbstractC5018id0 abstractC5018id0;
        C9036xd1 c9036xd1;
        JSONObject jSONObjectR2;
        C8165uN1 c8165uN1;
        Object objE;
        AbstractC0260Cm1 abstractC0260Cm2;
        C8165uN1 c8165uN2;
        C9036xd1 c9036xd2;
        JSONObject jSONObject4 = jSONObject;
        if (interfaceC4174fU instanceof C0364Dm1) {
            c0364Dm1 = (C0364Dm1) interfaceC4174fU;
            int i = c0364Dm1.X;
            if ((i & Integer.MIN_VALUE) != 0) {
                c0364Dm1.X = i - Integer.MIN_VALUE;
            } else {
                c0364Dm1 = new C0364Dm1(this, interfaceC4174fU);
            }
        } else {
            c0364Dm1 = new C0364Dm1(this, interfaceC4174fU);
        }
        Object objH2 = c0364Dm1.V;
        XU xu = XU.O;
        int i2 = c0364Dm1.X;
        C9103xs2 c9103xs2 = C9103xs2.b;
        C5352js2 c5352js2 = C5352js2.b;
        C8299us2 c8299us2 = C8299us2.b;
        EnumC9346ym1 enumC9346ym2 = EnumC9346ym1.P;
        EnumC9346ym1 enumC9346ym3 = EnumC9346ym1.O;
        C0052Am1 c0052Am2 = C0052Am1.a;
        if (i2 == 0) {
            Gg3.i(objH2);
            if (!AbstractC2894ag3.b(str, "nearby_send")) {
                return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("Unknown tool: ", str), false);
            }
            String strOptString3 = jSONObject4.optString("mode");
            String lowerCase = (strOptString3 == null || (string = AbstractC5868ln2.s0(strOptString3).toString()) == null) ? null : string.toLowerCase(Locale.ROOT);
            if (lowerCase == null) {
                lowerCase = "";
            }
            EnumC9346ym1 enumC9346ym4 = (lowerCase.length() == 0 || lowerCase.equals("tap") || lowerCase.equals("nfc") || !AbstractC6637of3.c(lowerCase)) ? enumC9346ym3 : enumC9346ym2;
            ExecutorC8203uX executorC8203uX = AbstractC5651l00.b;
            C0468Em1 c0468Em1 = new C0468Em1(this, null);
            c0364Dm1.R = this;
            c0364Dm1.S = jSONObject4;
            c0364Dm1.T = enumC9346ym4;
            c0364Dm1.X = 1;
            objH2 = AbstractC5030if3.h(executorC8203uX, c0468Em1, c0364Dm1);
            if (objH2 == xu) {
                return xu;
            }
            enumC9346ym1 = enumC9346ym4;
            c0676Gm1 = this;
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 4) {
                            if (i2 != 5) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            Gg3.i(objH2);
                            return objH2;
                        }
                        c8165uN2 = (C8165uN1) c0364Dm1.T;
                        c9036xd2 = (C9036xd1) c0364Dm1.S;
                        abstractC0260Cm2 = (AbstractC0260Cm1) c0364Dm1.R;
                        Gg3.i(objH2);
                        String str4 = c9036xd2.a;
                        AbstractC0493Es2 abstractC0493Es6 = ((C0156Bm1) abstractC0260Cm2).a;
                        c8165uN2.getClass();
                        return C8165uN1.a((AbstractC7094qN1) objH2, str4, abstractC0493Es6);
                    }
                    abstractC0260Cm1 = (AbstractC0260Cm1) c0364Dm1.S;
                    c0676Gm3 = (C0676Gm1) c0364Dm1.R;
                    Gg3.i(objH2);
                    c0052Am1 = c0052Am2;
                    abstractC5018id0 = (AbstractC5018id0) objH2;
                    if (!(abstractC5018id0 instanceof C4482gd0)) {
                        if (abstractC5018id0 instanceof C4750hd0) {
                            return ((C4750hd0) abstractC5018id0).a;
                        }
                        throw new C6288nN();
                    }
                    c9036xd1 = ((C4482gd0) abstractC5018id0).a;
                    if (abstractC0260Cm1 instanceof C0156Bm1) {
                        c8165uN1 = C8165uN1.a;
                        Ki3 ki3 = Ki3.b0;
                        Context context = c0676Gm3.c;
                        List listSingletonList = Collections.singletonList(c9036xd1.b);
                        List listSingletonList2 = Collections.singletonList(c9036xd1.d);
                        c0364Dm1.R = abstractC0260Cm1;
                        c0364Dm1.S = c9036xd1;
                        c0364Dm1.T = c8165uN1;
                        c0364Dm1.X = 4;
                        objE = ki3.E(context, listSingletonList, listSingletonList2, c0364Dm1);
                        if (objE == xu) {
                            return xu;
                        }
                        abstractC0260Cm2 = abstractC0260Cm1;
                        c8165uN2 = c8165uN1;
                        objH2 = objE;
                        c9036xd2 = c9036xd1;
                        String str5 = c9036xd2.a;
                        AbstractC0493Es2 abstractC0493Es7 = ((C0156Bm1) abstractC0260Cm2).a;
                        c8165uN2.getClass();
                        return C8165uN1.a((AbstractC7094qN1) objH2, str5, abstractC0493Es7);
                    }
                    if (abstractC0260Cm1 instanceof C9614zm1) {
                        Uri uri = c9036xd1.b;
                        c0364Dm1.R = null;
                        c0364Dm1.S = null;
                        c0364Dm1.X = 5;
                        objH2 = c0676Gm3.d(uri, c9036xd1.d, c9036xd1.a, c0364Dm1);
                        if (objH2 == xu) {
                            return xu;
                        }
                        return objH2;
                    }
                    if (!AbstractC2894ag3.b(abstractC0260Cm1, c0052Am1)) {
                        throw new C6288nN();
                    }
                    jSONObjectR2 = AbstractC0094Ax.r("success", "message", c0676Gm3.b.a() + " Tap se bhejna licence wala kaam hai, par Quick Share free hai: Boss se pooch lo, haan bolen to usi file ko nearby_send (mode quickshare) se bhejo. Dusre phone pe Quick Share se Accept karna hoga.", false);
                    if (AbstractC8011tn2.o(
                    /*  JADX ERROR: Method code generation error
                        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r16v0 ??
                        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
                        */
                    /*
                        Method dump skipped, instruction units count: 780
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.C0676Gm1.b(java.lang.String, org.json.JSONObject, fU):java.lang.Object");
                }

                @Override // defpackage.InterfaceC3035bC2
                public final List c() {
                    return Collections.singletonList(C7854tC2.a("nearby_send"));
                }

                /* JADX WARN: Code duplicated, block: B:35:0x00d9  */
                /* JADX WARN: Code duplicated, block: B:37:0x00eb  */
                /* JADX WARN: Code duplicated, block: B:38:0x00ed  */
                /* JADX WARN: Code duplicated, block: B:41:0x00fa  */
                /* JADX WARN: Code duplicated, block: B:49:0x0126 A[RETURN] */
                /* JADX WARN: Code duplicated, block: B:7:0x0017  */
                /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:48:0x0124 -> B:50:0x0127). Please report as a decompilation issue!!! */
                /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                    jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                    	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                    	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                    	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                    */
                public final java.lang.Object d(android.net.Uri r22, java.lang.String r23, java.lang.String r24, defpackage.InterfaceC4174fU r25) throws org.json.JSONException {
                    /*
                        Method dump skipped, instruction units count: 664
                        To view this dump change 'Code comments level' option to 'DEBUG'
                    */
                    throw new UnsupportedOperationException("Method not decompiled: defpackage.C0676Gm1.d(android.net.Uri, java.lang.String, java.lang.String, fU):java.lang.Object");
                }
            }
