package defpackage;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;

/* JADX INFO: renamed from: t6, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7823t6 extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ Map Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7823t6(Map map, int i) {
        super(1);
        this.P = i;
        this.Q = map;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        C6869pY0 c6869pY0B;
        String str;
        switch (this.P) {
            case 0:
                String str2 = (String) this.Q.get((JF2) obj);
                return str2 == null ? "" : str2;
            case 1:
                String strGroup = ((C6869pY0) obj).a.group();
                if (!C0387Ds0.d.a(strGroup) || (c6869pY0B = LQ1.b(C0387Ds0.c, strGroup)) == null || (str = (String) ((C6333nY0) c6869pY0B.a()).get(1)) == null || C0387Ds0.b(str)) {
                    return strGroup;
                }
                String strL0 = AbstractC5868ln2.l0(str, '?', str);
                String str3 = (String) this.Q.get(AbstractC5868ln2.s0(AbstractC5868ln2.X("./", AbstractC5868ln2.l0(strL0, '#', strL0))).toString());
                return str3 == null ? strGroup : AbstractC6079mb1.e("<style>\n", str3, "\n</style>");
            case 2:
                C6869pY0 c6869pY0 = (C6869pY0) obj;
                String str4 = (String) ((C6333nY0) c6869pY0.a()).get(1);
                boolean zB = C0387Ds0.b(str4);
                Matcher matcher = c6869pY0.a;
                if (zB) {
                    return matcher.group();
                }
                String strL1 = AbstractC5868ln2.l0(str4, '?', str4);
                String str5 = (String) this.Q.get(AbstractC5868ln2.s0(AbstractC5868ln2.X("./", AbstractC5868ln2.l0(strL1, '#', strL1))).toString());
                return str5 == null ? matcher.group() : AbstractC6079mb1.e("<script>\n", AbstractC8011tn2.r(str5, "</script", "<\\/script", false), "\n</script>");
            case 3:
                C5286jd2 c5286jd2 = (C5286jd2) obj;
                List<C5020id2> list = c5286jd2.m;
                ArrayList arrayList = new ArrayList(AbstractC7088qM.r(list, 10));
                for (C5020id2 c5020id2A : list) {
                    String str6 = (String) this.Q.get(Integer.valueOf(c5020id2A.b));
                    if (str6 != null) {
                        c5020id2A = C5020id2.a(c5020id2A, null, str6, false, 95);
                    }
                    arrayList.add(c5020id2A);
                }
                return C5286jd2.a(c5286jd2, null, null, null, null, null, null, false, 0, false, null, arrayList, null, 0L, 28671);
            default:
                return (String) this.Q.get((String) obj);
        }
    }
}
