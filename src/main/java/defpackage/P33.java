package defpackage;

/* JADX INFO: loaded from: classes.dex */
public abstract class P33 extends W33 implements InterfaceC3003b53 {
    protected C33 zzb;

    public final C33 n() {
        C33 c33 = this.zzb;
        if (c33.b) {
            this.zzb = c33.clone();
        }
        return this.zzb;
    }
}
