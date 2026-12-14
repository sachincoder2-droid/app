package defpackage;

import android.content.Context;
import java.util.ArrayList;
import java.util.ListIterator;
import java.util.Map;

/* JADX INFO: renamed from: j81, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C5156j81 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ Context S;
    public final /* synthetic */ C4205fb1 T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C5156j81(Context context, C4205fb1 c4205fb1, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = context;
        this.T = c4205fb1;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C5156j81) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C5156j81(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C5625ku c5625kuB = C9644zu.i.n(this.S).b();
        Map map = AbstractC2795aJ2.a;
        String strB = AbstractC2795aJ2.b(this.T.h);
        if (c5625kuB != null) {
            String str = c5625kuB.b;
            if (!AbstractC8011tn2.o(str)) {
                C3348cO0 c3348cO0 = new C3348cO0();
                c3348cO0.add(AbstractC5565kf3.c("Naam", str));
                c3348cO0.add(AbstractC5565kf3.c("Kaam", c5625kuB.c));
                c3348cO0.add(AbstractC5565kf3.c("Jagah", c5625kuB.d));
                c3348cO0.add(AbstractC5565kf3.c("Audience", c5625kuB.e));
                c3348cO0.add(AbstractC5565kf3.c("Services", AbstractC6552oM.Q(AbstractC6552oM.l0(c5625kuB.f, 6), ", ", null, null, null, 62)));
                c3348cO0.add(AbstractC5565kf3.c("Khaasiyat", AbstractC6552oM.Q(AbstractC6552oM.l0(c5625kuB.g, 6), ", ", null, null, null, 62)));
                c3348cO0.add(AbstractC5565kf3.c("Offers", AbstractC6552oM.Q(AbstractC6552oM.l0(c5625kuB.i, 3), ", ", null, null, null, 62)));
                c3348cO0.add(AbstractC5565kf3.c("Tone", c5625kuB.h));
                C3348cO0 c3348cO0C = AbstractC6820pM.c(c3348cO0);
                ArrayList arrayList = new ArrayList();
                ListIterator listIterator = c3348cO0C.listIterator(0);
                while (true) {
                    C2042Tq0 c2042Tq0 = (C2042Tq0) listIterator;
                    if (!c2042Tq0.hasNext()) {
                        break;
                    }
                    Object next = c2042Tq0.next();
                    if (((String) next).length() > 0) {
                        arrayList.add(next);
                    }
                }
                String strP0 = AbstractC5868ln2.p0(700, AbstractC6552oM.Q(arrayList, "\n", null, null, null, 62));
                String str2 = AbstractC8011tn2.o(strB) ? "Boss" : strB;
                if (AbstractC8011tn2.o(strB)) {
                    strB = "Boss";
                }
                return "\n\n## 💼 " + ((Object) str2) + " KA BUSINESS (active profile)\n" + strP0 + "\n\nMarketing, content, customers ya growth ki baat ho to **isi business ke hisaab se** jawab do.\nYe approved jaankari hai — iske bahar ki services, daam ya offers **khud se mat banao**.\nPost/reel/carousel likhna, content calendar, marketing plan, profile badalna: `find_tool` se dhoondo\n(`create_content`, `content_calendar`, `marketing_plan`, `business_profile`). Jo bhi likho wo\n**suggestion** hai — approve " + ((Object) strB) + " karega, tum khud publish nahi karti.\n";
            }
        }
        return "";
    }
}
