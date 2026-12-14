package defpackage;

import android.content.Context;
import com.getmaya.android.ui.UnlockActivity;
import java.io.File;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class XQ0 implements InterfaceC3035bC2 {
    public final Context a;
    public final List b = AbstractC6820pM.i("unlock_phone", "get_lock_state");

    public XQ0(Context context) {
        this.a = context;
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List a() {
        return this.b;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0037  */
    @Override // defpackage.InterfaceC3035bC2
    public final Object b(String str, JSONObject jSONObject, InterfaceC4174fU interfaceC4174fU) {
        String str2;
        String str3;
        if (AbstractC2894ag3.b(str, "unlock_phone")) {
            return d(interfaceC4174fU);
        }
        if (!AbstractC2894ag3.b(str, "get_lock_state")) {
            return AbstractC0094Ax.r("success", "message", AbstractC1329Mu.h("Unknown tool: ", str), false);
        }
        Context context = this.a;
        boolean zL = AbstractC4510gi3.l(context);
        boolean zM = AbstractC4510gi3.m(context);
        boolean zN = AbstractC4510gi3.n(context);
        C4309fz1 c4309fz1 = C4309fz1.a;
        if (!zN) {
            str2 = "not needed";
        } else if (!C4309fz1.i(context)) {
            str2 = "not set up";
        } else if (c4309fz1.h(context)) {
            str2 = "armed — Maya can draw it herself";
        } else if (c4309fz1.j(context)) {
            str2 = "on, but auto-draw is paused for a few minutes after repeated failures";
        } else if (c4309fz1.f(context)) {
            str2 = "saved but switched off";
        } else {
            str2 = "not set up";
        }
        if (!AbstractC4510gi3.l(context) && AbstractC4510gi3.m(context)) {
            str3 = "khula hai";
        } else if (AbstractC4510gi3.n(context)) {
            str3 = c4309fz1.b(context) ? "main khud try karungi, warna tumhara fingerprint" : "tumhara fingerprint ya PIN chahiye";
        } else {
            str3 = "bas screen on karni hai";
        }
        StringBuilder sbD = AbstractC2868ab2.d("Locked: ", ", screen on: ", ", PIN/pattern set: ", zL, zM);
        sbD.append(zN);
        sbD.append(", Maya's pattern unlock: ");
        sbD.append(str2);
        sbD.append(". Screen chalane ke liye: ");
        return AbstractC0094Ax.r("success", "message", NK.h(sbD, str3, "."), true);
    }

    @Override // defpackage.InterfaceC3035bC2
    public final List c() {
        return AbstractC6820pM.i(C7854tC2.a("unlock_phone"), C7854tC2.a("get_lock_state"));
    }

    /* JADX WARN: Code duplicated, block: B:124:0x023c  */
    /* JADX WARN: Code duplicated, block: B:126:0x023f  */
    /* JADX WARN: Code duplicated, block: B:127:0x0241  */
    /* JADX WARN: Code duplicated, block: B:130:0x0248 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:131:0x024a  */
    /* JADX WARN: Code duplicated, block: B:132:0x0256  */
    /* JADX WARN: Code duplicated, block: B:135:0x0262  */
    /* JADX WARN: Code duplicated, block: B:137:0x0266  */
    /* JADX WARN: Code duplicated, block: B:140:0x026d  */
    /* JADX WARN: Code duplicated, block: B:141:0x0275 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:142:0x0277 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:143:0x0279  */
    /* JADX WARN: Code duplicated, block: B:145:0x0281  */
    /* JADX WARN: Code duplicated, block: B:146:0x0284  */
    /* JADX WARN: Code duplicated, block: B:148:0x028a  */
    /* JADX WARN: Code duplicated, block: B:149:0x0297  */
    /* JADX WARN: Code duplicated, block: B:151:0x029a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:152:0x029c  */
    /* JADX WARN: Code duplicated, block: B:154:0x02a0  */
    /* JADX WARN: Code duplicated, block: B:158:0x02ae  */
    /* JADX WARN: Code duplicated, block: B:159:0x02b2  */
    /* JADX WARN: Code duplicated, block: B:162:0x02c0  */
    /* JADX WARN: Code duplicated, block: B:165:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:168:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:52:0x0137  */
    /* JADX WARN: Code duplicated, block: B:54:0x013a  */
    /* JADX WARN: Code duplicated, block: B:55:0x013f  */
    /* JADX WARN: Code duplicated, block: B:58:0x0148  */
    /* JADX WARN: Code duplicated, block: B:59:0x014b  */
    /* JADX WARN: Code duplicated, block: B:61:0x0153  */
    /* JADX WARN: Code duplicated, block: B:62:0x0156  */
    /* JADX WARN: Code duplicated, block: B:64:0x015a  */
    /* JADX WARN: Code duplicated, block: B:68:0x0181  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v2, types: [lH2] */
    /* JADX WARN: Type inference failed for: r3v24 */
    /* JADX WARN: Type inference failed for: r3v25 */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [int] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r5v0, types: [boolean] */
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
    public final Object d(InterfaceC4174fU interfaceC4174fU) throws JSONException {
        WQ0 wq0;
        boolean zN;
        boolean z;
        EnumC8410vH2 enumC8410vH2;
        int i;
        long j;
        XQ0 xq0;
        YG2 yg2;
        String str;
        String str2;
        String str3;
        Object objH;
        int i2;
        boolean z2;
        XQ0 xq1;
        EnumC8410vH2 enumC8410vH3;
        YG2 yg3;
        int i3;
        EnumC8410vH2 enumC8410vH4;
        EG0 eg0;
        String strName;
        int i4;
        int i5;
        JSONObject jSONObjectR;
        JSONObject jSONObjectPut;
        String strE;
        ?? r3;
        JSONObject jSONObjectR2;
        String strF;
        JSONObject jSONObjectR3;
        Context context;
        ?? r4;
        boolean z3;
        boolean z4;
        String strE2;
        JSONObject jSONObjectR4;
        if (interfaceC4174fU instanceof WQ0) {
            wq0 = (WQ0) interfaceC4174fU;
            int i6 = wq0.Z;
            if ((i6 & Integer.MIN_VALUE) != 0) {
                wq0.Z = i6 - Integer.MIN_VALUE;
            } else {
                wq0 = new WQ0(this, interfaceC4174fU);
            }
        } else {
            wq0 = new WQ0(this, interfaceC4174fU);
        }
        Object obj = wq0.X;
        XU xu = XU.O;
        int i7 = wq0.Z;
        C4309fz1 c4309fz1 = C4309fz1.a;
        String str4 = "needs_input";
        String str5 = "message";
        String str6 = "success";
        if (i7 == 0) {
            Gg3.i(obj);
            Context context2 = this.a;
            if (AbstractC4510gi3.j(context2)) {
                return AbstractC0094Ax.r("success", "message", "Phone pehle se khula hai.", true);
            }
            zN = AbstractC4510gi3.n(context2);
            ?? r5 = UnlockActivity.P;
            EnumC8410vH2 enumC8410vH2C = C5731lH2.c(context2);
            int i8 = (enumC8410vH2C == null || !enumC8410vH2C.a()) ? 0 : 1;
            if (enumC8410vH2C == EnumC8410vH2.GUARDIAN_OFF) {
                AbstractC3806e6.c("UNLOCK guardian off - saved credential for any voice (owner's rule 2026-10-26)");
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            QA0 qa0 = new QA0(this, 8);
            wq0.R = this;
            wq0.S = enumC8410vH2C;
            wq0.T = zN;
            wq0.U = i8;
            wq0.W = jCurrentTimeMillis;
            wq0.Z = 1;
            z = false;
            Object objH2 = r5.h(this.a, i8, qa0, true, wq0);
            if (objH2 == xu) {
                return xu;
            }
            enumC8410vH2 = enumC8410vH2C;
            obj = objH2;
            i = i8;
            j = jCurrentTimeMillis;
            xq0 = this;
        } else {
            if (i7 != 1) {
                if (i7 == 2) {
                    j = wq0.W;
                    i3 = wq0.U;
                    yg3 = (YG2) wq0.S;
                    enumC8410vH4 = (EnumC8410vH2) wq0.R;
                    Gg3.i(obj);
                    str6 = "success";
                    str5 = "message";
                    str4 = "needs_input";
                    z = false;
                    enumC8410vH2 = enumC8410vH4;
                    i = i3;
                    yg2 = yg3;
                    C6803pH2 c6803pH2 = C6803pH2.a;
                    OG0 og0 = OG0.a;
                    eg0 = OG0.c;
                    if (eg0 != null || OG0.d < j) {
                        eg0 = null;
                    }
                    if (eg0 != null) {
                        strName = eg0.name();
                    } else {
                        strName = null;
                    }
                    if (AbstractC2894ag3.b(strName, "DISPATCH_FAILED")) {
                        i4 = 1;
                        i5 = 2;
                    } else if (AbstractC2894ag3.b(strName, "WRONG")) {
                        i4 = 1;
                        i5 = 3;
                    } else {
                        i4 = 1;
                        i5 = 1;
                    }
                    if (i5 != i4) {
                        File file = AbstractC3806e6.a;
                        AbstractC3806e6.c("UNLOCK waiting tried=".concat(AbstractC7055qD2.m(i5).toLowerCase(Locale.ROOT)));
                    }
                    jSONObjectR = AbstractC0094Ax.r(str6, str5, C6803pH2.c(3, i5, yg2.b), z);
                    if (!AbstractC8011tn2.o(str4)) {
                        jSONObjectR.put("_reason", str4);
                    }
                    jSONObjectPut = jSONObjectR.put("after_unlock", C6803pH2.b(3, i5)).put("_own_words", true).put("_after_unlock", true);
                    if (enumC8410vH2 != null && i == 0 && (strE = Ke3.e(enumC8410vH2, z, z)) != null) {
                        jSONObjectPut.put("why_not_pin", strE);
                    }
                    return jSONObjectPut;
                }
                if (i7 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                int i9 = wq0.V;
                i2 = wq0.U;
                z2 = wq0.T;
                enumC8410vH3 = (EnumC8410vH2) wq0.S;
                xq1 = (XQ0) wq0.R;
                Gg3.i(obj);
                str6 = "success";
                str5 = "message";
                str = "needs_input";
                str3 = null;
                r4 = i9;
                if (r4 == 0 && enumC8410vH3.b() && C4309fz1.c(xq1.a)) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (r4 != 0) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                strE2 = Ke3.e(enumC8410vH3, z4, z3);
                if (strE2 != null) {
                    if (r4 != 0) {
                        return AbstractC0094Ax.r(str6, str5, "Phone khul gaya. ".concat(strE2), true);
                    }
                    jSONObjectR4 = AbstractC0094Ax.r(str6, str5, strE2, false);
                    if (AbstractC8011tn2.o(str)) {
                        return jSONObjectR4;
                    }
                    jSONObjectR4.put("_reason", str);
                    return jSONObjectR4;
                }
                xq0 = xq1;
                i = i2;
                zN = z2;
                r3 = r4;
                if (r3 != 0) {
                    return AbstractC0094Ax.r(str6, str5, "Phone khul gaya.", true);
                }
                if (zN) {
                    jSONObjectR2 = AbstractC0094Ax.r(str6, str5, "Screen on nahi ho payi. Ek baar phone jaga do.", false);
                    if (AbstractC8011tn2.o(str)) {
                        return jSONObjectR2;
                    }
                    jSONObjectR2.put("_reason", str);
                    return jSONObjectR2;
                }
                if (i != 0) {
                    context = xq0.a;
                    if (!c4309fz1.a(context)) {
                        strF = "Is phone pe pattern surakshit tarike se save nahi ho pa raha, isliye ye feature band hai. Bina encryption ke rakhna theek nahi.";
                    } else if (c4309fz1.j(context)) {
                        strF = AbstractC2951au1.f(c4309fz1.l(context), "Lagataar 3 baar galat gaya, to maine khud try karna thodi der ke liye rok diya hai — ", " minute me apne aap chalu ho jayega, feature band nahi hua. Ya to phone ka lock badal gaya hai, ya jagah sahi nahi hai.");
                    } else {
                        strF = str3;
                    }
                } else {
                    strF = str3;
                }
                if (strF == null) {
                    if (i != 0) {
                        strF = "Try kiya par phone nahi khula. Ek baar khud unlock kar do.";
                    } else {
                        strF = "Unlock nahi hua — fingerprint/PIN wali screen aayi thi par confirm nahi hua. Phone unlock karke phir bolo.";
                    }
                }
                jSONObjectR3 = AbstractC0094Ax.r(str6, str5, strF, false);
                if (AbstractC8011tn2.o(str)) {
                    return jSONObjectR3;
                }
                jSONObjectR3.put("_reason", str);
                return jSONObjectR3;
            }
            j = wq0.W;
            i = wq0.U;
            boolean z5 = wq0.T;
            EnumC8410vH2 enumC8410vH5 = (EnumC8410vH2) wq0.S;
            xq0 = (XQ0) wq0.R;
            Gg3.i(obj);
            enumC8410vH2 = enumC8410vH5;
            zN = z5;
            z = false;
        }
        yg2 = (YG2) obj;
        CH2 ch2 = yg2.a;
        if (ch2 == CH2.WAITING) {
            if (enumC8410vH2 != null && i == 0) {
                Context context3 = xq0.a;
                wq0.R = enumC8410vH2;
                wq0.S = yg2;
                wq0.U = i;
                wq0.W = j;
                wq0.Z = 2;
                if ((!enumC8410vH2.b() ? Boolean.FALSE : AbstractC5030if3.h(AbstractC5651l00.b, new X60(context3.getApplicationContext(), enumC8410vH2, null), wq0)) == xu) {
                    return xu;
                }
                yg3 = yg2;
                i3 = i;
                enumC8410vH4 = enumC8410vH2;
                enumC8410vH2 = enumC8410vH4;
                i = i3;
                yg2 = yg3;
            }
            C6803pH2 c6803pH3 = C6803pH2.a;
            OG0 og1 = OG0.a;
            eg0 = OG0.c;
            if (eg0 != null) {
                eg0 = null;
            } else {
                eg0 = null;
            }
            if (eg0 != null) {
                strName = eg0.name();
            } else {
                strName = null;
            }
            if (AbstractC2894ag3.b(strName, "DISPATCH_FAILED")) {
                i4 = 1;
                i5 = 2;
            } else if (AbstractC2894ag3.b(strName, "WRONG")) {
                i4 = 1;
                i5 = 3;
            } else {
                i4 = 1;
                i5 = 1;
            }
            if (i5 != i4) {
                File file2 = AbstractC3806e6.a;
                AbstractC3806e6.c("UNLOCK waiting tried=".concat(AbstractC7055qD2.m(i5).toLowerCase(Locale.ROOT)));
            }
            jSONObjectR = AbstractC0094Ax.r(str6, str5, C6803pH2.c(3, i5, yg2.b), z);
            if (!AbstractC8011tn2.o(str4)) {
                jSONObjectR.put("_reason", str4);
            }
            jSONObjectPut = jSONObjectR.put("after_unlock", C6803pH2.b(3, i5)).put("_own_words", true).put("_after_unlock", true);
            if (enumC8410vH2 != null) {
                jSONObjectPut.put("why_not_pin", strE);
            }
            return jSONObjectPut;
        }
        str = str4;
        ?? r6 = ch2 == CH2.UNLOCKED ? 1 : z;
        int iOrdinal = ch2.ordinal();
        if (iOrdinal == 0 || iOrdinal == 1) {
            str2 = null;
        } else if (iOrdinal == 2) {
            str2 = "Theek hai, phone unlock nahi kiya. Jab kholna ho to bolna.";
        } else if (iOrdinal == 3) {
            str2 = "Screen band ho gayi, isliye unlock ka intezaar chhod diya. Phone khol ke phir bolo.";
        } else if (iOrdinal != 4) {
            if (iOrdinal != 5) {
                throw new C6288nN();
            }
            str2 = null;
        } else {
            str2 = "Unlock wali screen nahi khul payi. Phone khud unlock karke phir bolo.";
        }
        if (str2 != null) {
            String str7 = ch2 == CH2.NOT_SHOWN ? "blocked_by_os" : str;
            JSONObject jSONObjectR5 = AbstractC0094Ax.r(str6, str5, str2, z);
            if (!AbstractC8011tn2.o(str7)) {
                jSONObjectR5.put("_reason", str7);
            }
            return jSONObjectR5;
        }
        if (enumC8410vH2 == null || i != 0) {
            str3 = null;
            r3 = r6;
        } else {
            Context context4 = xq0.a;
            wq0.R = xq0;
            wq0.S = enumC8410vH2;
            wq0.T = zN;
            wq0.U = i;
            wq0.V = r6;
            wq0.Z = 3;
            if (enumC8410vH2.b()) {
                str3 = null;
                objH = AbstractC5030if3.h(AbstractC5651l00.b, new X60(context4.getApplicationContext(), enumC8410vH2, null), wq0);
            } else {
                objH = Boolean.FALSE;
                str3 = null;
            }
            if (objH == xu) {
                return xu;
            }
            i2 = i;
            z2 = zN;
            xq1 = xq0;
            enumC8410vH3 = enumC8410vH2;
            r4 = r6;
            if (r4 == 0) {
                z3 = false;
            } else {
                z3 = false;
            }
            if (r4 != 0) {
                z4 = true;
            } else {
                z4 = false;
            }
            strE2 = Ke3.e(enumC8410vH3, z4, z3);
            if (strE2 != null) {
                if (r4 != 0) {
                    return AbstractC0094Ax.r(str6, str5, "Phone khul gaya. ".concat(strE2), true);
                }
                jSONObjectR4 = AbstractC0094Ax.r(str6, str5, strE2, false);
                if (AbstractC8011tn2.o(str)) {
                    return jSONObjectR4;
                }
                jSONObjectR4.put("_reason", str);
                return jSONObjectR4;
            }
            xq0 = xq1;
            i = i2;
            zN = z2;
            r3 = r4;
        }
        if (r3 != 0) {
            return AbstractC0094Ax.r(str6, str5, "Phone khul gaya.", true);
        }
        if (zN) {
            jSONObjectR2 = AbstractC0094Ax.r(str6, str5, "Screen on nahi ho payi. Ek baar phone jaga do.", false);
            if (AbstractC8011tn2.o(str)) {
                return jSONObjectR2;
            }
            jSONObjectR2.put("_reason", str);
            return jSONObjectR2;
        }
        if (i != 0) {
            context = xq0.a;
            if (!c4309fz1.a(context)) {
                strF = "Is phone pe pattern surakshit tarike se save nahi ho pa raha, isliye ye feature band hai. Bina encryption ke rakhna theek nahi.";
            } else if (c4309fz1.j(context)) {
                strF = AbstractC2951au1.f(c4309fz1.l(context), "Lagataar 3 baar galat gaya, to maine khud try karna thodi der ke liye rok diya hai — ", " minute me apne aap chalu ho jayega, feature band nahi hua. Ya to phone ka lock badal gaya hai, ya jagah sahi nahi hai.");
            } else {
                strF = str3;
            }
        } else {
            strF = str3;
        }
        if (strF == null) {
            if (i != 0) {
                strF = "Try kiya par phone nahi khula. Ek baar khud unlock kar do.";
            } else {
                strF = "Unlock nahi hua — fingerprint/PIN wali screen aayi thi par confirm nahi hua. Phone unlock karke phir bolo.";
            }
        }
        jSONObjectR3 = AbstractC0094Ax.r(str6, str5, strF, false);
        if (AbstractC8011tn2.o(str)) {
            return jSONObjectR3;
        }
        jSONObjectR3.put("_reason", str);
        return jSONObjectR3;
    }
}
