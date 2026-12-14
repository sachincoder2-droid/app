package defpackage;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: r91, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C7304r91 extends HH0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ C0853Ie2 Q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7304r91(C0853Ie2 c0853Ie2, int i) {
        super(0);
        this.P = i;
        this.Q = c0853Ie2;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        switch (this.P) {
            case 0:
                C0853Ie2.N(this.Q);
                return UG2.a;
            case 1:
                return this.Q.T(false);
            default:
                List listB = this.Q.b.b();
                ArrayList<C5286jd2> arrayList = new ArrayList();
                for (Object obj : listB) {
                    if (((C5286jd2) obj).c()) {
                        arrayList.add(obj);
                    }
                }
                ArrayList arrayList2 = new ArrayList(AbstractC7088qM.r(arrayList, 10));
                for (C5286jd2 c5286jd2 : arrayList) {
                    arrayList2.add(new C5911ly1(c5286jd2.a, c5286jd2.h));
                }
                return arrayList2;
        }
    }
}
