package defpackage;

import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: renamed from: ag0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2891ag0 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ String R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2891ag0(String str, int i, String str2) {
        super(1);
        this.P = i;
        this.Q = str;
        this.R = str2;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x012b  */
    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        boolean z = false;
        String str = this.Q;
        String str2 = this.R;
        switch (this.P) {
            case 0:
                C2206Vf0 c2206Vf0 = (C2206Vf0) obj;
                if (str.length() <= 0 || !AbstractC8011tn2.n(c2206Vf0.b, str)) {
                    z = AbstractC8011tn2.u(c2206Vf0.c.toLowerCase(Locale.ROOT), str2, false);
                }
                return Boolean.valueOf(z);
            case 1:
                int iIntValue = ((Number) obj).intValue();
                List list = KH1.a;
                return KH1.p("room.quick", iIntValue, new C5911ly1("room", str), new C5911ly1("key", str2));
            case 2:
                int iIntValue2 = ((Number) obj).intValue();
                List list2 = KH1.a;
                return KH1.p("room.react", iIntValue2, new C5911ly1("room", str), new C5911ly1("emoji", str2));
            case 3:
                int iIntValue3 = ((Number) obj).intValue();
                List list3 = KH1.a;
                List list4 = XD.a;
                return KH1.p("room.text", iIntValue3, new C5911ly1("room", str), new C5911ly1("text", AbstractC5868ln2.s0(str2).toString()));
            case 4:
                int iIntValue4 = ((Number) obj).intValue();
                List list5 = KH1.a;
                return KH1.p("dm.send", iIntValue4, new C5911ly1("to", str), new C5911ly1("text", str2));
            case 5:
                int iIntValue5 = ((Number) obj).intValue();
                List list6 = KH1.a;
                return KH1.p(str, iIntValue5, new C5911ly1("room", str2));
            case 6:
                Map.Entry entry = (Map.Entry) obj;
                if (AbstractC2894ag3.b(((G42) entry.getValue()).d, str)) {
                    String str3 = ((G42) entry.getValue()).c;
                    K42 k42 = K42.a;
                    if (AbstractC2894ag3.b(str3, K42.k(str2))) {
                        z = true;
                    }
                }
                return Boolean.valueOf(z);
            default:
                C0874Ik c0874Ik = (C0874Ik) obj;
                int iC = AbstractC0094Ax.C(c0874Ik.a);
                if (iC == 0) {
                    str = "Them";
                } else if (iC != 1) {
                    if (iC != 2) {
                        throw new C6288nN();
                    }
                    str = str2;
                }
                return NK.g(str, ": ", AbstractC5868ln2.p0(240, AbstractC5868ln2.s0(c0874Ik.b).toString().replace('\n', ' ')));
        }
    }
}
