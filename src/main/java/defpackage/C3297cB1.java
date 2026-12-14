package defpackage;

import android.content.Context;
import android.net.Uri;
import java.io.File;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: cB1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3297cB1 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;
    public final /* synthetic */ C5434kA1 T;
    public final /* synthetic */ String U;
    public final /* synthetic */ String V;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3297cB1(Context context, C5434kA1 c5434kA1, String str, String str2, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
        this.T = c5434kA1;
        this.U = str;
        this.V = str2;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3297cB1) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3297cB1(this.S, this.T, this.U, this.V, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:35:0x0084  */
    /* JADX WARN: Code duplicated, block: B:37:0x0091  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:42:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:45:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:53:0x00da  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:62:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:64:0x0106  */
    /* JADX WARN: Code duplicated, block: B:66:0x0110  */
    /* JADX WARN: Code duplicated, block: B:69:0x0125  */
    /* JADX WARN: Code duplicated, block: B:71:0x012c  */
    /* JADX WARN: Code duplicated, block: B:73:0x0134  */
    /* JADX WARN: Code duplicated, block: B:74:0x0136  */
    /* JADX WARN: Code duplicated, block: B:77:0x013f  */
    /* JADX WARN: Code duplicated, block: B:78:0x0143  */
    /* JADX WARN: Instruction removed from duplicated block: B:42:0x00aa, please report this as an issue */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) throws JSONException, InterruptedException {
        C9304yd1 c9304yd1;
        String str;
        C9036xd1 c9036xd1C;
        C0104Az1 c0104Az1K;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        YA1 ya1;
        JSONObject jSONObjectR;
        String strE;
        JSONObject jSONObjectR2;
        JSONObject jSONObjectR3;
        Object nu1;
        C0104Az1 c0104Az1K2;
        Gg3.i(obj);
        List list = AbstractC6089md1.a;
        String str7 = this.U;
        boolean zC = AbstractC6089md1.c(str7);
        C5434kA1 c5434kA1 = this.T;
        if (!zC) {
            c9304yd1 = new C9304yd1(this.S);
            if (!c9304yd1.d()) {
                jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Gallery/files ki permission OFF hai (Maya app ki Settings → Advanced → Permissions → 'Gallery aur files' → Allow karo), phir file dhoondh ke PC ko bhej dungi. Ya PC hub me 'PC ko file bhejo' se khud chuno.", false);
                if (!AbstractC8011tn2.o("needs_permission")) {
                    jSONObjectR3.put("_reason", "needs_permission");
                }
                return new ZA1(jSONObjectR3);
            }
            str = this.V;
            if (AbstractC2894ag3.b(str, "screenshot")) {
                c9036xd1C = c9304yd1.h(0L);
            } else if (AbstractC6089md1.c(str7)) {
                c9036xd1C = c9304yd1.e(str7);
            } else {
                c9036xd1C = c9304yd1.c(str7, Y03.c(str));
            }
            if (c9036xd1C == null) {
                if (AbstractC8011tn2.o(str7)) {
                    strE = AbstractC6079mb1.e("Bhejne layak koi ", AbstractC2894ag3.b(str, "screenshot") ? "screenshot" : "file", " nahi mili.");
                } else {
                    strE = AbstractC6079mb1.e("'", str7, "' naam ki koi file nahi mili. Naam ya path ek baar check karo.");
                }
                jSONObjectR2 = AbstractC0094Ax.r("success", "message", strE, false);
                if (!AbstractC8011tn2.o("not_found")) {
                    jSONObjectR2.put("_reason", "not_found");
                }
                return new ZA1(jSONObjectR2);
            }
            c0104Az1K = c5434kA1.k(c9036xd1C.b);
            str2 = c9036xd1C.a;
            if (c0104Az1K == null) {
                jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", str2, "' mili par padhi nahi ja saki."), false);
                if (!AbstractC8011tn2.o("file_source_unreadable")) {
                    jSONObjectR.put("_reason", "file_source_unreadable");
                }
                return new ZA1(jSONObjectR);
            }
            str3 = c0104Az1K.b;
            if (AbstractC8011tn2.o(str3)) {
                str4 = str2;
            } else {
                str4 = str3;
            }
            str5 = c0104Az1K.c;
            if (AbstractC8011tn2.o(str5)) {
                str6 = c9036xd1C.d;
            } else {
                str6 = str5;
            }
            ya1 = new YA1(new C0104Az1(c0104Az1K.a, c0104Az1K.d, str4, str6));
        } else {
            if (AbstractC6089md1.b(str7)) {
                JSONObject jSONObjectR4 = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("Ye file Termux ke private folder me hai (", str7, "): wahan tak main nahi pahunch sakti. Pehle termux_run se use phone ki storage me copy karo (jaise /sdcard/Maya/), phir naye path se bhejo."), false);
                if (!AbstractC8011tn2.o("blocked_by_os")) {
                    jSONObjectR4.put("_reason", "blocked_by_os");
                }
                return new ZA1(jSONObjectR4);
            }
            String strE2 = AbstractC6089md1.e(str7);
            if (strE2 == null) {
                strE2 = str7;
            }
            File file = new File(strE2);
            try {
                nu1 = Boolean.valueOf(file.isFile() && file.canRead());
            } catch (Throwable th) {
                nu1 = new NU1(th);
            }
            Object obj2 = Boolean.FALSE;
            if (nu1 instanceof NU1) {
                nu1 = obj2;
            }
            if (!((Boolean) nu1).booleanValue() || (c0104Az1K2 = c5434kA1.k(Uri.fromFile(file))) == null) {
                c9304yd1 = new C9304yd1(this.S);
                if (!c9304yd1.d()) {
                    jSONObjectR3 = AbstractC0094Ax.r("success", "message", "Gallery/files ki permission OFF hai (Maya app ki Settings → Advanced → Permissions → 'Gallery aur files' → Allow karo), phir file dhoondh ke PC ko bhej dungi. Ya PC hub me 'PC ko file bhejo' se khud chuno.", false);
                    if (!AbstractC8011tn2.o("needs_permission")) {
                        jSONObjectR3.put("_reason", "needs_permission");
                    }
                    return new ZA1(jSONObjectR3);
                }
                str = this.V;
                if (AbstractC2894ag3.b(str, "screenshot")) {
                    c9036xd1C = c9304yd1.h(0L);
                } else if (AbstractC6089md1.c(str7)) {
                    c9036xd1C = c9304yd1.e(str7);
                } else {
                    c9036xd1C = c9304yd1.c(str7, Y03.c(str));
                }
                if (c9036xd1C == null) {
                    if (AbstractC8011tn2.o(str7)) {
                        strE = AbstractC6079mb1.e("Bhejne layak koi ", AbstractC2894ag3.b(str, "screenshot") ? "screenshot" : "file", " nahi mili.");
                    } else {
                        strE = AbstractC6079mb1.e("'", str7, "' naam ki koi file nahi mili. Naam ya path ek baar check karo.");
                    }
                    jSONObjectR2 = AbstractC0094Ax.r("success", "message", strE, false);
                    if (!AbstractC8011tn2.o("not_found")) {
                        jSONObjectR2.put("_reason", "not_found");
                    }
                    return new ZA1(jSONObjectR2);
                }
                c0104Az1K = c5434kA1.k(c9036xd1C.b);
                str2 = c9036xd1C.a;
                if (c0104Az1K == null) {
                    jSONObjectR = AbstractC0094Ax.r("success", "message", AbstractC6079mb1.e("'", str2, "' mili par padhi nahi ja saki."), false);
                    if (!AbstractC8011tn2.o("file_source_unreadable")) {
                        jSONObjectR.put("_reason", "file_source_unreadable");
                    }
                    return new ZA1(jSONObjectR);
                }
                str3 = c0104Az1K.b;
                if (AbstractC8011tn2.o(str3)) {
                    str4 = str2;
                } else {
                    str4 = str3;
                }
                str5 = c0104Az1K.c;
                if (AbstractC8011tn2.o(str5)) {
                    str6 = c9036xd1C.d;
                } else {
                    str6 = str5;
                }
                ya1 = new YA1(new C0104Az1(c0104Az1K.a, c0104Az1K.d, str4, str6));
            } else {
                ya1 = new YA1(c0104Az1K2);
            }
        }
        return ya1;
    }
}
