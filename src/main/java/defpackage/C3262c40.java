package defpackage;

import android.hardware.camera2.params.DynamicRangeProfiles;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: renamed from: c40, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3262c40 implements InterfaceC2727a40 {
    public static final LS1 a = new LS1(new C3262c40());
    public static final Set b = Collections.singleton(W30.d);

    @Override // defpackage.InterfaceC2727a40
    public final Set a() {
        return b;
    }

    @Override // defpackage.InterfaceC2727a40
    public final Set b(W30 w30) {
        Re3.b("DynamicRange is not supported: " + w30, W30.d.equals(w30));
        return b;
    }

    @Override // defpackage.InterfaceC2727a40
    public final DynamicRangeProfiles c() {
        return null;
    }
}
