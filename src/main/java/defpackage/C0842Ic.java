package defpackage;

import java.util.HashMap;

/* JADX INFO: renamed from: Ic, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0842Ic extends HH0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ int P;
    public final /* synthetic */ AbstractC1465Oc Q;
    public final /* synthetic */ HI0 R;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0842Ic(AbstractC1465Oc abstractC1465Oc, HI0 hi0, int i) {
        super(1);
        this.P = i;
        this.Q = abstractC1465Oc;
        this.R = hi0;
    }

    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        switch (this.P) {
            case 0:
                InterfaceC1443Nw1 interfaceC1443Nw1 = (InterfaceC1443Nw1) obj;
                C6608oa c6608oa = interfaceC1443Nw1 instanceof C6608oa ? (C6608oa) interfaceC1443Nw1 : null;
                AbstractC1465Oc abstractC1465Oc = this.Q;
                if (c6608oa != null) {
                    HashMap<AbstractC1465Oc, HI0> holderToLayoutNode = c6608oa.getAndroidViewsHandler$ui_release().getHolderToLayoutNode();
                    HI0 hi0 = this.R;
                    holderToLayoutNode.put(abstractC1465Oc, hi0);
                    c6608oa.getAndroidViewsHandler$ui_release().addView(abstractC1465Oc);
                    c6608oa.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().put(hi0, abstractC1465Oc);
                    abstractC1465Oc.setImportantForAccessibility(1);
                    EL2.d(abstractC1465Oc, new C3128ba(c6608oa, hi0, c6608oa));
                }
                if (abstractC1465Oc.getView().getParent() != abstractC1465Oc) {
                    abstractC1465Oc.addView(abstractC1465Oc.getView());
                }
                break;
            case 1:
                RB0.a(this.Q, this.R);
                break;
            default:
                AbstractC1465Oc abstractC1465Oc2 = this.Q;
                RB0.a(abstractC1465Oc2, this.R);
                ((C6608oa) abstractC1465Oc2.Q).l0 = true;
                break;
        }
        return UG2.a;
    }
}
