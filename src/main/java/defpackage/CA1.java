package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class CA1 extends HH0 implements InterfaceC0555Fi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ TD0 Q;
    public final /* synthetic */ String R;
    public final /* synthetic */ String S;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ CA1(TD0 td0, String str, String str2, int i) {
        super(2);
        this.P = i;
        this.Q = td0;
        this.R = str;
        this.S = str2;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00a7  */
    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        UG2 ug2;
        String str;
        C9185yA1 c9185yA1;
        switch (this.P) {
            case 0:
                return new C5911ly1(UG2.a, Boolean.valueOf(((C9453zA1) obj).a(this.Q, this.R, this.S, ((Number) obj2).longValue())));
            case 1:
                return new C5911ly1(UG2.a, Boolean.valueOf(((C9453zA1) obj).b(this.Q, this.R, this.S, ((Number) obj2).longValue())));
            default:
                C9453zA1 c9453zA1 = (C9453zA1) obj;
                long jLongValue = ((Number) obj2).longValue();
                UG2 ug3 = UG2.a;
                LinkedHashMap linkedHashMap = c9453zA1.a;
                TD0 td0 = this.Q;
                String str2 = this.S;
                boolean zB = false;
                if (td0 != null) {
                    String str3 = td0.a;
                    if (!AbstractC8011tn2.o(str3)) {
                        IA1 ia1E = Pa3.e(td0.b);
                        if (ia1E == null || ia1E.P) {
                            C9185yA1 c9185yA2 = (C9185yA1) linkedHashMap.get(str3);
                            if (c9185yA2 == null) {
                                zB = c9453zA1.b(td0, "", str2, jLongValue);
                                c9453zA1.d(str3);
                            } else if (c9185yA2.c.P) {
                                IA1 ia1 = IA1.R;
                                String strP0 = AbstractC5868ln2.p0(4000, str2);
                                if (AbstractC8011tn2.o(strP0)) {
                                    strP0 = c9185yA2.i;
                                }
                                ug2 = ug3;
                                linkedHashMap.put(str3, C9185yA1.a(c9185yA2, null, ia1, 0, null, jLongValue, 0L, strP0, 0.0d, false, null, false, null, null, 32443));
                                zB = true;
                            }
                        } else {
                            C9185yA1 c9185yA3 = (C9185yA1) linkedHashMap.get(str3);
                            String str4 = c9185yA3 != null ? c9185yA3.b : null;
                            if (str4 == null) {
                                str4 = "";
                            }
                            zB = c9453zA1.a(td0, str4, str2, jLongValue);
                        }
                        ug2 = ug3;
                    } else {
                        ug2 = ug3;
                        str = this.R;
                        if (str != null && (c9185yA1 = (C9185yA1) linkedHashMap.get(str)) != null && c9185yA1.c.P) {
                            linkedHashMap.put(c9185yA1.a, C9185yA1.a(c9185yA1, null, IA1.V, 0, null, jLongValue, jLongValue, AbstractC5868ln2.p0(4000, str2), 0.0d, true, null, false, null, null, 31291));
                            zB = true;
                        }
                    }
                } else {
                    ug2 = ug3;
                    str = this.R;
                    if (str != null) {
                        linkedHashMap.put(c9185yA1.a, C9185yA1.a(c9185yA1, null, IA1.V, 0, null, jLongValue, jLongValue, AbstractC5868ln2.p0(4000, str2), 0.0d, true, null, false, null, null, 31291));
                        zB = true;
                    }
                }
                return new C5911ly1(ug2, Boolean.valueOf(zB));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CA1(String str, TD0 td0, String str2) {
        super(2);
        this.P = 2;
        this.R = str;
        this.Q = td0;
        this.S = str2;
    }
}
