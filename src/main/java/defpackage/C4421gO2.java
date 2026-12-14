package defpackage;

import android.media.AudioRouting;

/* JADX INFO: renamed from: gO2, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C4421gO2 implements AudioRouting.OnRoutingChangedListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ AO2 b;

    public /* synthetic */ C4421gO2(AO2 ao2, int i) {
        this.a = i;
        this.b = ao2;
    }

    @Override // android.media.AudioRouting.OnRoutingChangedListener
    public final void onRoutingChanged(AudioRouting audioRouting) {
        switch (this.a) {
            case 0:
                this.b.g0 = true;
                break;
            default:
                this.b.g0 = true;
                break;
        }
    }
}
