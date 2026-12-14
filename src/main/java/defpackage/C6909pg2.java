package defpackage;

import android.content.Context;
import com.getmaya.android.MayaApplication;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: pg2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6909pg2 {
    /* JADX WARN: Code duplicated, block: B:28:0x0088  */
    /* JADX WARN: Code duplicated, block: B:29:0x008b  */
    /* JADX WARN: Code duplicated, block: B:31:0x008e  */
    /* JADX WARN: Code duplicated, block: B:40:0x00be  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:43:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(InterfaceC4174fU interfaceC4174fU, Context context, String str) {
        C5569kg2 c5569kg2;
        C6909pg2 c6909pg2;
        C2893ag2 c2893ag2;
        boolean zBooleanValue;
        Integer num;
        String strJ;
        String str2;
        if (interfaceC4174fU instanceof C5569kg2) {
            c5569kg2 = (C5569kg2) interfaceC4174fU;
            int i = c5569kg2.W;
            if ((i & Integer.MIN_VALUE) != 0) {
                c5569kg2.W = i - Integer.MIN_VALUE;
            } else {
                c5569kg2 = new C5569kg2(this, interfaceC4174fU);
            }
        } else {
            c5569kg2 = new C5569kg2(this, interfaceC4174fU);
        }
        Object objQ = c5569kg2.U;
        XU xu = XU.O;
        int i2 = c5569kg2.W;
        if (i2 != 0) {
            if (i2 == 1) {
                str = c5569kg2.T;
                context = (Context) c5569kg2.S;
                c6909pg2 = (C6909pg2) c5569kg2.R;
                Gg3.i(objQ);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c2893ag2 = (C2893ag2) c5569kg2.S;
                str = (String) c5569kg2.R;
                Gg3.i(objQ);
            }
            zBooleanValue = ((Boolean) objQ).booleanValue();
            List list = AbstractC9320yg2.a;
            if (c2893ag2 != null) {
                num = c2893ag2.d;
            } else {
                num = null;
            }
            Boolean boolValueOf = c2893ag2 != null ? Boolean.valueOf(c2893ag2.i) : null;
            String strJ2 = AbstractC9320yg2.j(str);
            if (num != null || boolValueOf == null) {
                strJ = "Board aate hi dikhega kaun si goti kiski hai.";
            } else {
                strJ = AbstractC1258Mc0.j("Boss ki goti ", AbstractC9320yg2.a(num.intValue()), " hai. ", boolValueOf.booleanValue() ? "Pehle Boss phenkenge." : AbstractC6079mb1.e("Pehle ", strJ2, " phenkenge."));
            }
            if (zBooleanValue) {
                str2 = "Board screen pe hai. ";
            } else {
                str2 = "";
            }
            StringBuilder sbC = AbstractC2868ab2.c(strJ2, " ke saath saanp-seedhi shuru. ", strJ, " ", str2);
            sbC.append("Boss ka dice snakes_roll se; 'tu meri jagah phenk de' pe snakes_roll by_maya=true. Jo tum bologi wo sirf Boss ke phone pe hai, dost tak nahi jaata. Dice ka number aur goti ki jagah sirf app batata hai: kabhi khud mat banana.");
            return AbstractC0094Ax.r("success", "message", sbC.toString(), true);
        }
        Gg3.i(objQ);
        try {
            C1169Lf2.a.g(context);
        } catch (Throwable unused) {
        }
        C6105mg2 c6105mg2 = new C6105mg2(2, null);
        c5569kg2.R = this;
        c5569kg2.S = context;
        c5569kg2.T = str;
        c5569kg2.W = 1;
        objQ = AbstractC6885pb3.q(4000L, c6105mg2, c5569kg2);
        if (objQ == xu) {
            return xu;
        }
        c6909pg2 = this;
        C2893ag2 c2893ag3 = (C2893ag2) objQ;
        c5569kg2.R = str;
        c5569kg2.S = c2893ag3;
        c5569kg2.T = null;
        c5569kg2.W = 2;
        Object objC = c6909pg2.c(c5569kg2, context, "play_room");
        if (objC == xu) {
            return xu;
        }
        c2893ag2 = c2893ag3;
        objQ = objC;
        zBooleanValue = ((Boolean) objQ).booleanValue();
        List list2 = AbstractC9320yg2.a;
        if (c2893ag2 != null) {
            num = c2893ag2.d;
        } else {
            num = null;
        }
        if (c2893ag2 != null) {
        }
        String strJ3 = AbstractC9320yg2.j(str);
        if (num != null) {
            strJ = "Board aate hi dikhega kaun si goti kiski hai.";
        } else {
            strJ = "Board aate hi dikhega kaun si goti kiski hai.";
        }
        if (zBooleanValue) {
            str2 = "Board screen pe hai. ";
        } else {
            str2 = "";
        }
        StringBuilder sbC2 = AbstractC2868ab2.c(strJ3, " ke saath saanp-seedhi shuru. ", strJ, " ", str2);
        sbC2.append("Boss ka dice snakes_roll se; 'tu meri jagah phenk de' pe snakes_roll by_maya=true. Jo tum bologi wo sirf Boss ke phone pe hai, dost tak nahi jaata. Dice ka number aur goti ki jagah sirf app batata hai: kabhi khud mat banana.");
        return AbstractC0094Ax.r("success", "message", sbC2.toString(), true);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(boolean z, InterfaceC4174fU interfaceC4174fU) throws JSONException {
        C6373ng2 c6373ng2;
        FW1 fw1;
        ArrayList arrayListL;
        if (interfaceC4174fU instanceof C6373ng2) {
            c6373ng2 = (C6373ng2) interfaceC4174fU;
            int i = c6373ng2.U;
            if ((i & Integer.MIN_VALUE) != 0) {
                c6373ng2.U = i - Integer.MIN_VALUE;
            } else {
                c6373ng2 = new C6373ng2(this, interfaceC4174fU);
            }
        } else {
            c6373ng2 = new C6373ng2(this, interfaceC4174fU);
        }
        Object objH = c6373ng2.S;
        XU xu = XU.O;
        int i2 = c6373ng2.U;
        if (i2 == 0) {
            Gg3.i(objH);
            Context context = MayaApplication.O;
            Context context2 = MayaApplication.O;
            if (z && context2 != null && (fw1 = (FW1) C5730lH1.Y.k(context2).i.O.getValue()) != null && fw1.c()) {
                if (fw1.h == GW1.PLAYING) {
                    JSONObject jSONObjectR = AbstractC0094Ax.r("success", "message", "Ye random match hai (anjaan khiladi ke saath): isme tum Boss ki jagah nahi chal sakti aur chaal bhi nahi bata sakti, ye fair nahi hoga. Kuch nahi chala. Boss se bas itna kaho: \"random match me main tere liye nahi chal sakti, ye fair nahi hoga\". Boss khud chalein.", false);
                    if (!AbstractC8011tn2.o("blocked_by_policy")) {
                        jSONObjectR.put("_reason", "blocked_by_policy");
                    }
                    return jSONObjectR;
                }
            }
            C1169Lf2 c1169Lf2 = C1169Lf2.a;
            c6373ng2.R = z;
            c6373ng2.U = 1;
            objH = c1169Lf2.h(z, true, c6373ng2);
            if (objH == xu) {
                return xu;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z = c6373ng2.R;
            Gg3.i(objH);
        }
        C0025Af2 c0025Af2 = (C0025Af2) objH;
        C1169Lf2 c1169Lf3 = C1169Lf2.a;
        C2893ag2 c2893ag2 = (C2893ag2) C1169Lf2.f.getValue();
        AbstractC6726p03 abstractC6726p03 = c0025Af2.a;
        if (abstractC6726p03 == null) {
            C7739sm2 c7739sm2 = c0025Af2.b.i;
            if (c2893ag2 != null) {
                arrayListL = C1169Lf2.j(c2893ag2);
            } else {
                C8511vf2 c8511vf2 = C8511vf2.a;
                arrayListL = C8511vf2.l(c7739sm2.j.a);
            }
            StringBuilder sb = new StringBuilder();
            sb.append(z ? "Tumne Boss ki jagah dice phenka (server ne nikala, dost ko dikhega ki tumne phenka): " : "Boss ka dice (server ne nikala): ");
            sb.append(c7739sm2.b + " aaya. " + AbstractC9320yg2.f(c7739sm2) + ". ");
            sb.append(c7739sm2.i ? AbstractC9320yg2.c(c7739sm2.a, arrayListL) : AbstractC9320yg2.g(c7739sm2, arrayListL));
            sb.append(' ');
            sb.append(AbstractC9320yg2.l(c7739sm2.j, arrayListL));
            sb.append(" Ek chhoti line bolo; jo tum bologi wo sirf Boss ke phone pe hai, dost ko nahi jaata. Dice ka number aur goti ki jagah sirf app batata hai: kabhi khud mat banana.");
            return AbstractC0094Ax.r("success", "message", sb.toString(), true);
        }
        if (abstractC6726p03 instanceof C9315yf2) {
            C9315yf2 c9315yf2 = (C9315yf2) abstractC6726p03;
            int iC = AbstractC0094Ax.C(c9315yf2.b);
            if (iC != 0) {
                if (iC == 6) {
                    JSONObject jSONObjectR2 = AbstractC0094Ax.r("success", "message", "Ye rated game hai: isme tum Boss ki jagah nahi phenk sakti. Boss khud phenkein.", false);
                    if (AbstractC8011tn2.o("blocked_by_policy")) {
                        return jSONObjectR2;
                    }
                    jSONObjectR2.put("_reason", "blocked_by_policy");
                    return jSONObjectR2;
                }
                if (iC != 2) {
                    if (iC == 3) {
                        JSONObject jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Abhi Boss ki baari nahi - abhi dost ki (wo apne phone pe phenkenge) baari hai. snakes_roll dobara MAT karo: Boss ki baari aate hi bataya jayega. Boss ko bas ek chhoti line me bata do kiski baari hai.", false);
                        if (!AbstractC8011tn2.o("needs_input")) {
                            jSONObjectR3.put("_reason", "needs_input");
                        }
                        return jSONObjectR3.put("_own_words", true);
                    }
                    JSONObject jSONObjectR4 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Ye dice nahi phenka ja saka (", AbstractC2868ab2.e(c9315yf2.b).toLowerCase(Locale.ROOT), ")."), false);
                    if (AbstractC8011tn2.o("error")) {
                        return jSONObjectR4;
                    }
                    jSONObjectR4.put("_reason", "error");
                    return jSONObjectR4;
                }
            }
            JSONObject jSONObjectR5 = AbstractC0094Ax.r("success", "message", "Dost wali game khatam ho chuki.", false);
            if (AbstractC8011tn2.o("nothing_to_do")) {
                return jSONObjectR5;
            }
            jSONObjectR5.put("_reason", "nothing_to_do");
            return jSONObjectR5;
        }
        if (abstractC6726p03.equals(C9047xf2.b)) {
            JSONObject jSONObjectR6 = AbstractC0094Ax.r("success", "message", "Games server se connection nahi hai: dice nahi phenka.", false);
            if (AbstractC8011tn2.o("unreachable")) {
                return jSONObjectR6;
            }
            jSONObjectR6.put("_reason", "unreachable");
            return jSONObjectR6;
        }
        if (abstractC6726p03.equals(C9047xf2.d)) {
            JSONObject jSONObjectR7 = AbstractC0094Ax.r("success", "message", "Dice bheja par server ka jawab nahi aaya: gaya ya nahi, board pe dikhega. Dobara mat phenkna jab tak board na hile.", false);
            if (AbstractC8011tn2.o("unverified")) {
                return jSONObjectR7;
            }
            jSONObjectR7.put("_reason", "unverified");
            return jSONObjectR7;
        }
        if (abstractC6726p03.equals(C9047xf2.c)) {
            JSONObject jSONObjectR8 = AbstractC0094Ax.r("success", "message", "Server ne is baari ka dice pehle hi nikal diya tha par phone tak number nahi pahuncha. Thoda ruko, phir board dekho.", false);
            if (AbstractC8011tn2.o("unverified")) {
                return jSONObjectR8;
            }
            jSONObjectR8.put("_reason", "unverified");
            return jSONObjectR8;
        }
        if (!(abstractC6726p03 instanceof C9583zf2)) {
            throw new C6288nN();
        }
        JSONObject jSONObjectR9 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Server ne mana kiya (", ((C9583zf2) abstractC6726p03).b, ")."), false);
        if (AbstractC8011tn2.o("error")) {
            return jSONObjectR9;
        }
        jSONObjectR9.put("_reason", "error");
        return jSONObjectR9;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0092  */
    /* JADX WARN: Code duplicated, block: B:31:0x00a4 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:30:0x00a2 -> B:32:0x00a5). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public final java.lang.Object c(defpackage.InterfaceC4174fU r8, android.content.Context r9, java.lang.String r10) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof defpackage.C6641og2
            if (r0 == 0) goto L13
            r0 = r8
            og2 r0 = (defpackage.C6641og2) r0
            int r1 = r0.X
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.X = r1
            goto L18
        L13:
            og2 r0 = new og2
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.V
            XU r1 = defpackage.XU.O
            int r2 = r0.X
            r3 = 1
            if (r2 == 0) goto L39
            if (r2 != r3) goto L31
            int r9 = r0.U
            int r10 = r0.T
            rE0 r2 = r0.S
            java.lang.String r4 = r0.R
            defpackage.Gg3.i(r8)
            r8 = r4
            goto La5
        L31:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L39:
            defpackage.Gg3.i(r8)
            java.lang.String r8 = "snakes"
            boolean r8 = defpackage.AbstractC2894ag3.b(r10, r8)
            if (r8 == 0) goto L59
            Yl2 r8 = defpackage.C8511vf2.o
            java.lang.Object r2 = r8.getValue()
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
            int r2 = r2 + r3
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r4 = 0
            r8.j(r4, r2)
        L59:
            rE0 r8 = com.getmaya.android.MainActivity.n0
            boolean r2 = com.getmaya.android.MainActivity.o0
            if (r2 == 0) goto L6a
            java.lang.String r2 = com.getmaya.android.MainActivity.r0
            boolean r2 = defpackage.AbstractC2894ag3.b(r2, r10)
            if (r2 == 0) goto L6a
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            return r8
        L6a:
            boolean r2 = com.getmaya.android.MainActivity.o0
            if (r2 == 0) goto L74
            Yl2 r9 = com.getmaya.android.MainActivity.p0
            r9.i(r10)
            goto L88
        L74:
            android.content.Intent r2 = new android.content.Intent     // Catch: java.lang.Throwable -> L88
            java.lang.Class<com.getmaya.android.MainActivity> r4 = com.getmaya.android.MainActivity.class
            r2.<init>(r9, r4)     // Catch: java.lang.Throwable -> L88
            r4 = 805306368(0x30000000, float:4.656613E-10)
            r2.addFlags(r4)     // Catch: java.lang.Throwable -> L88
            java.lang.String r4 = "open_route"
            r2.putExtra(r4, r10)     // Catch: java.lang.Throwable -> L88
            r9.startActivity(r2)     // Catch: java.lang.Throwable -> L88
        L88:
            r9 = 30
            r2 = 0
            r6 = r2
            r2 = r8
            r8 = r10
            r10 = r9
            r9 = r6
        L90:
            if (r9 >= r10) goto Lb9
            r0.R = r8
            r0.S = r2
            r0.T = r10
            r0.U = r9
            r0.X = r3
            r4 = 100
            java.lang.Object r4 = defpackage.R03.b(r4, r0)
            if (r4 != r1) goto La5
            return r1
        La5:
            r2.getClass()
            boolean r4 = com.getmaya.android.MainActivity.o0
            if (r4 == 0) goto Lb7
            java.lang.String r4 = com.getmaya.android.MainActivity.r0
            boolean r4 = defpackage.AbstractC2894ag3.b(r4, r8)
            if (r4 == 0) goto Lb7
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            return r8
        Lb7:
            int r9 = r9 + r3
            goto L90
        Lb9:
            java.lang.Boolean r8 = java.lang.Boolean.FALSE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.C6909pg2.c(fU, android.content.Context, java.lang.String):java.lang.Object");
    }
}
