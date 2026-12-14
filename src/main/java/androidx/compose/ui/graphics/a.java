package androidx.compose.ui.graphics;

import androidx.security.crypto.MasterKey;
import defpackage.AbstractC1402Nm0;
import defpackage.AbstractC5416k63;
import defpackage.BE2;
import defpackage.E92;
import defpackage.InterfaceC0139Bi0;
import defpackage.InterfaceC3170bi1;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final InterfaceC3170bi1 a(InterfaceC3170bi1 interfaceC3170bi1, InterfaceC0139Bi0 interfaceC0139Bi0) {
        return interfaceC3170bi1.k(new BlockGraphicsLayerElement(interfaceC0139Bi0));
    }

    public static InterfaceC3170bi1 b(InterfaceC3170bi1 interfaceC3170bi1, float f, float f2, float f3, float f4, float f5, E92 e92, boolean z, int i) {
        float f6 = (i & 1) != 0 ? 1.0f : f;
        float f7 = (i & 2) != 0 ? 1.0f : f2;
        float f8 = (i & 4) != 0 ? 1.0f : f3;
        float f9 = (i & 32) != 0 ? 0.0f : f4;
        float f10 = (i & MasterKey.DEFAULT_AES_GCM_MASTER_KEY_SIZE) != 0 ? 0.0f : f5;
        long j = BE2.b;
        E92 e93 = (i & 2048) != 0 ? AbstractC5416k63.a : e92;
        boolean z2 = (i & 4096) != 0 ? false : z;
        long j2 = AbstractC1402Nm0.a;
        return interfaceC3170bi1.k(new GraphicsLayerElement(f6, f7, f8, 0.0f, 0.0f, f9, 0.0f, 0.0f, f10, 8.0f, j, e93, z2, null, j2, j2, 0));
    }
}
