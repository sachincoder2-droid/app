package defpackage;

/* JADX INFO: renamed from: cz1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3506cz1 {
    public final boolean a;
    public final boolean b;

    public AbstractC3506cz1(int i, boolean z, boolean z2) {
        z = (i & 1) != 0 ? false : z;
        z2 = (i & 2) != 0 ? false : z2;
        this.a = z;
        this.b = z2;
    }
}
