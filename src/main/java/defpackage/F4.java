package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class F4 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ boolean R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ F4(String str, int i, boolean z) {
        super(1);
        this.P = i;
        this.Q = str;
        this.R = z;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        boolean z = this.R;
        String str = this.Q;
        switch (this.P) {
            case 0:
                C3724dn c3724dn = (C3724dn) obj;
                return Boolean.valueOf(!AbstractC2894ag3.b(c3724dn.b, str) && (z || !c3724dn.g));
            case 1:
                C5137j42 c5137j42 = (C5137j42) obj;
                AbstractC8084u42.e(c5137j42, str);
                AbstractC8084u42.f(c5137j42);
                if (z) {
                    AbstractC8084u42.d(c5137j42);
                }
                return UG2.a;
            case 2:
                int iIntValue = ((Number) obj).intValue();
                List list = KH1.a;
                return KH1.p("room.answer_draw", iIntValue, new C5911ly1("room", str), new C5911ly1("accept", Boolean.valueOf(z)));
            case 3:
                int iIntValue2 = ((Number) obj).intValue();
                List list2 = KH1.a;
                return KH1.p("friend.answer", iIntValue2, new C5911ly1("from", str), new C5911ly1("accept", Boolean.valueOf(z)));
            case 4:
                int iIntValue3 = ((Number) obj).intValue();
                List list3 = KH1.a;
                return KH1.p("invite.answer", iIntValue3, new C5911ly1("invite", str), new C5911ly1("accept", Boolean.valueOf(z)));
            default:
                int iIntValue4 = ((Number) obj).intValue();
                List list4 = KH1.a;
                return KH1.p("room.chat_answer", iIntValue4, new C5911ly1("room", str), new C5911ly1("accept", Boolean.valueOf(z)));
        }
    }
}
