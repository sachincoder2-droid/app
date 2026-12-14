package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class TX0 extends AbstractC1386Ni0 implements InterfaceC0035Ai0 {
    public final /* synthetic */ int W;
    public final /* synthetic */ Object X;
    public final /* synthetic */ Object Y;
    public final /* synthetic */ Object Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TX0(C1010Js c1010Js, InterfaceC7876tI0 interfaceC7876tI0, InterfaceC0035Ai0 interfaceC0035Ai0) {
        super(0, PU0.class, "localRect", "bringChildIntoView$localRect(Landroidx/compose/foundation/relocation/BringIntoViewResponderNode;Landroidx/compose/ui/layout/LayoutCoordinates;Lkotlin/jvm/functions/Function0;)Landroidx/compose/ui/geometry/Rect;", 0);
        this.W = 2;
        this.X = c1010Js;
        this.Y = interfaceC7876tI0;
        this.Z = interfaceC0035Ai0;
    }

    @Override // defpackage.InterfaceC0035Ai0
    public final Object a() {
        UG2 ug2 = UG2.a;
        Object obj = this.Y;
        Object obj2 = this.X;
        Object obj3 = this.Z;
        switch (this.W) {
            case 0:
                ((C5730lH1) obj2).k();
                ((VZ0) ((InterfaceC0139Bi0) obj)).k((String) obj3);
                return ug2;
            case 1:
                EQ eq = AbstractC4191fY0.a;
                ((C5730lH1) obj2).k();
                ((VZ0) ((InterfaceC0139Bi0) obj)).k((String) obj3);
                return ug2;
            default:
                return C1010Js.Q0((C1010Js) obj2, (InterfaceC7876tI0) obj, (InterfaceC0035Ai0) obj3);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TX0(C5730lH1 c5730lH1, VZ0 vz0, String str, int i) {
        super(0, PU0.class, "withMaya", "MatchScreen$withMaya(Lcom/getmaya/android/play/PlayClient;Lkotlin/jvm/functions/Function1;Ljava/lang/String;)V", 0);
        this.W = i;
        switch (i) {
            case 1:
                this.X = c5730lH1;
                this.Y = vz0;
                this.Z = str;
                super(0, PU0.class, "withMaya", "MatchScreen$withMaya(Lcom/getmaya/android/play/PlayClient;Lkotlin/jvm/functions/Function1;Ljava/lang/String;)V", 0);
                break;
            default:
                this.X = c5730lH1;
                this.Y = vz0;
                this.Z = str;
                break;
        }
    }
}
