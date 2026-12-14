package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class Ga3 extends AbstractBinderC6771p93 {
    public final byte[] c;

    public Ga3(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.c = bArr;
    }

    @Override // defpackage.AbstractBinderC6771p93
    public final byte[] i() {
        return this.c;
    }
}
