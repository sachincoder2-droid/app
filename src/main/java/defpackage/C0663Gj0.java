package defpackage;

/* JADX INFO: renamed from: Gj0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C0663Gj0 extends AbstractC1386Ni0 implements InterfaceC0139Bi0 {
    public final /* synthetic */ InterfaceC0035Ai0 W;
    public final /* synthetic */ InterfaceC0035Ai0 X;
    public final /* synthetic */ InterfaceC0035Ai0 Y;
    public final /* synthetic */ InterfaceC0035Ai0 Z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0663Gj0(TZ0 tz0, InterfaceC0035Ai0 interfaceC0035Ai0, InterfaceC0035Ai0 interfaceC0035Ai1, InterfaceC0035Ai0 interfaceC0035Ai2) {
        super(1, PU0.class, "openWithMaya", "GamesScreen$openWithMaya(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/lang/String;)V", 0);
        this.W = tz0;
        this.X = interfaceC0035Ai0;
        this.Y = interfaceC0035Ai1;
        this.Z = interfaceC0035Ai2;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // defpackage.InterfaceC0139Bi0
    public final Object k(Object obj) {
        String str = (String) obj;
        switch (str.hashCode()) {
            case -1367590532:
                if (str.equals("carrom")) {
                    this.Z.a();
                }
                break;
            case -898031821:
                if (str.equals("snakes")) {
                    this.Y.a();
                }
                break;
            case 3333076:
                if (str.equals("ludo")) {
                    this.X.a();
                }
                break;
            case 94627584:
                if (str.equals("chess")) {
                    this.W.a();
                }
                break;
        }
        return UG2.a;
    }
}
