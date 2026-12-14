package defpackage;

import android.content.ContentValues;
import android.content.Context;
import android.os.Build;
import android.provider.MediaStore;

/* JADX INFO: renamed from: dz, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C3771dz extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public final /* synthetic */ C5109iz S;
    public final /* synthetic */ String T;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3771dz(C5109iz c5109iz, String str, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        this.S = c5109iz;
        this.T = str;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C3771dz) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C3771dz(this.S, this.T, interfaceC4174fU);
    }

    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        Gg3.i(obj);
        C5109iz c5109iz = this.S;
        C3338cL2 c3338cL2 = c5109iz.k;
        if (c3338cL2 == null) {
            return new C1761Qy("Camera ready nahi hai.", null, false);
        }
        if (c5109iz.l != null) {
            return new C1761Qy("Recording pehle se chal rahi hai.", null, false);
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("_display_name", AbstractC6079mb1.f("Maya_", C5109iz.c(c5109iz), "_", C5109iz.d(this.T), ".mp4"));
        contentValues.put("mime_type", "video/mp4");
        if (Build.VERSION.SDK_INT >= 29) {
            contentValues.put("relative_path", "Movies/Maya");
        }
        Context context = c5109iz.a;
        LS1 ls1 = new LS1(context.getContentResolver(), MediaStore.Video.Media.EXTERNAL_CONTENT_URI);
        ((C8890x5) ls1.O).f = contentValues;
        C9572zd1 c9572zd1C = ls1.c();
        c5109iz.m = null;
        c5109iz.n = false;
        VO1 vo1 = (VO1) c3338cL2.H();
        vo1.getClass();
        c5109iz.l = new C8890x5(context, vo1, c9572zd1C).J(AbstractC4986iW.i(context), new C2969az(c5109iz, 1));
        return new C1761Qy("Recording start 🎥", null, true);
    }
}
