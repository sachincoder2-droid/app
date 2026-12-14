package defpackage;

/* JADX INFO: loaded from: classes.dex */
public final class DY2 implements InterfaceC7209qo {
    public final /* synthetic */ C0467Em0 a;

    public DY2(C0467Em0 c0467Em0) {
        this.a = c0467Em0;
    }

    @Override // defpackage.InterfaceC7209qo
    public final void a(boolean z) {
        HandlerC5267jZ2 handlerC5267jZ2 = this.a.m;
        handlerC5267jZ2.sendMessage(handlerC5267jZ2.obtainMessage(1, Boolean.valueOf(z)));
    }
}
