package defpackage;

/* JADX INFO: renamed from: dx, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3763dx extends AbstractC8061u0 {
    public final /* synthetic */ C4031ex V;

    public C3763dx(C4031ex c4031ex) {
        this.V = c4031ex;
    }

    @Override // defpackage.AbstractC8061u0
    public final String g() {
        C3229bx c3229bx = (C3229bx) this.V.O.get();
        if (c3229bx == null) {
            return "Completer object has been garbage collected, future will fail soon";
        }
        return "tag=[" + c3229bx.a + "]";
    }
}
