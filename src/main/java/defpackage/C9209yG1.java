package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.json.JSONObject;

/* JADX INFO: renamed from: yG1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C9209yG1 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ String Q;
    public final /* synthetic */ int R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9209yG1(int i, String str, int i2) {
        super(1);
        this.P = i2;
        this.R = i;
        this.Q = str;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        String string;
        String str = this.Q;
        int i = this.R;
        switch (this.P) {
            case 0:
                int iIntValue = ((Number) obj).intValue();
                List list = KH1.a;
                return KH1.n(iIntValue, str, i);
            case 1:
                int iIntValue2 = ((Number) obj).intValue();
                List list2 = KH1.a;
                if (str.equals("carrom")) {
                    Set set = AbstractC6508oB.a;
                    string = new JSONObject().put("physics", 1).toString();
                } else {
                    string = "{}";
                }
                return KH1.p("room.open", iIntValue2, new C5911ly1("game", str), new C5911ly1("options", KH1.j(string)), new C5911ly1("size", Integer.valueOf(i)));
            case 2:
                int iIntValue3 = ((Number) obj).intValue();
                List list3 = KH1.a;
                return KH1.n(iIntValue3, str, i);
            case 3:
                int iIntValue4 = ((Number) obj).intValue();
                List list4 = KH1.a;
                return KH1.p("room.roll", iIntValue4, new C5911ly1("room", str), new C5911ly1("seq", Integer.valueOf(i)));
            case 4:
                C5286jd2 c5286jd2 = (C5286jd2) obj;
                List<C5020id2> list5 = c5286jd2.m;
                ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list5, 10));
                for (C5020id2 c5020id2A : list5) {
                    if (c5020id2A.b == i) {
                        c5020id2A = C5020id2.a(c5020id2A, null, str, false, 95);
                    }
                    arrayList.add(c5020id2A);
                }
                return C5286jd2.a(c5286jd2, null, null, null, null, null, null, false, 0, false, null, arrayList, null, 0L, 28671);
            default:
                C5286jd2 c5286jd3 = (C5286jd2) obj;
                List<C5020id2> list6 = c5286jd3.m;
                ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(list6, 10));
                for (C5020id2 c5020id2A2 : list6) {
                    if (c5020id2A2.b == i) {
                        c5020id2A2 = C5020id2.a(c5020id2A2, AbstractC5868ln2.s0(str).toString(), null, false, 119);
                    }
                    arrayList2.add(c5020id2A2);
                }
                return C5286jd2.a(c5286jd3, null, null, null, null, null, null, false, 0, false, null, arrayList2, null, 0L, 28671);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C9209yG1(String str, int i, int i2) {
        super(1);
        this.P = i2;
        this.Q = str;
        this.R = i;
    }
}
