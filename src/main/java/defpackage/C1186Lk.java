package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: renamed from: Lk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C1186Lk extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C2017Tk Q;
    public final /* synthetic */ InterfaceC6123mk1 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C1186Lk(C2017Tk c2017Tk, InterfaceC6123mk1 interfaceC6123mk1, int i) {
        super(1);
        this.P = i;
        this.Q = c2017Tk;
        this.R = interfaceC6123mk1;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        UG2 ug2 = UG2.a;
        C2017Tk c2017Tk = this.Q;
        InterfaceC6123mk1 interfaceC6123mk1 = this.R;
        switch (this.P) {
            case 0:
                Boolean bool = (Boolean) obj;
                boolean zBooleanValue = bool.booleanValue();
                interfaceC6123mk1.setValue(bool);
                AbstractC6494o8.p(c2017Tk.a, "enabled", zBooleanValue);
                if (zBooleanValue) {
                    AbstractC6494o8.p(c2017Tk.a, "setup_done", true);
                }
                break;
            case 1:
                Boolean bool2 = (Boolean) obj;
                boolean zBooleanValue2 = bool2.booleanValue();
                interfaceC6123mk1.setValue(bool2);
                AbstractC6494o8.p(c2017Tk.a, "only_asleep", zBooleanValue2);
                break;
            case 2:
                interfaceC6123mk1.setValue(AbstractC5868ln2.p0(1200, (String) obj));
                c2017Tk.n((String) interfaceC6123mk1.getValue());
                break;
            case 3:
                interfaceC6123mk1.setValue(AbstractC5868ln2.p0(300, (String) obj));
                c2017Tk.a.edit().putString("fallback", AbstractC5868ln2.p0(300, AbstractC5868ln2.s0((String) interfaceC6123mk1.getValue()).toString())).apply();
                break;
            case 4:
                String str = (String) obj;
                interfaceC6123mk1.setValue(str);
                List listD0 = AbstractC5868ln2.d0(str, new char[]{','}, 0, 6);
                ArrayList arrayList = new ArrayList(AbstractC7088qM.r(listD0, 10));
                Iterator it = listD0.iterator();
                while (it.hasNext()) {
                    AbstractC0094Ax.w((String) it.next(), arrayList);
                }
                ArrayList arrayList2 = new ArrayList();
                for (Object obj2 : arrayList) {
                    if (((String) obj2).length() > 0) {
                        arrayList2.add(obj2);
                    }
                }
                c2017Tk.a.edit().putString("allow", AbstractC6552oM.Q(arrayList2, "|", null, null, C3673dc.g0, 30)).apply();
                break;
            case 5:
                String str2 = (String) obj;
                interfaceC6123mk1.setValue(str2);
                List listD1 = AbstractC5868ln2.d0(str2, new char[]{','}, 0, 6);
                ArrayList arrayList3 = new ArrayList(AbstractC7088qM.r(listD1, 10));
                Iterator it2 = listD1.iterator();
                while (it2.hasNext()) {
                    AbstractC0094Ax.w((String) it2.next(), arrayList3);
                }
                ArrayList arrayList4 = new ArrayList();
                for (Object obj3 : arrayList3) {
                    if (((String) obj3).length() > 0) {
                        arrayList4.add(obj3);
                    }
                }
                c2017Tk.a.edit().putString("block", AbstractC6552oM.Q(arrayList4, "|", null, null, C3673dc.h0, 30)).apply();
                break;
            default:
                Boolean bool3 = (Boolean) obj;
                boolean zBooleanValue3 = bool3.booleanValue();
                interfaceC6123mk1.setValue(bool3);
                AbstractC6494o8.p(c2017Tk.a, "support_unsaved_only", zBooleanValue3);
                break;
        }
        return ug2;
    }
}
