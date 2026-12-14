package defpackage;

import android.media.MediaPlayer;
import android.os.SystemClock;
import com.getmaya.android.wallpaper.MayaWallpaperService;
import java.io.File;
import java.io.Serializable;

/* JADX INFO: renamed from: yc1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C9299yc1 implements MediaPlayer.OnErrorListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Serializable b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ C9299yc1(int i, Serializable serializable, Object obj, Object obj2) {
        this.a = i;
        this.b = serializable;
        this.c = obj;
        this.d = obj2;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        switch (this.a) {
            case 0:
                EnumC3991en enumC3991en = (EnumC3991en) this.b;
                C2195Vc1 c2195Vc1 = (C2195Vc1) this.c;
                MayaWallpaperService mayaWallpaperService = (MayaWallpaperService) this.d;
                File file = AbstractC3806e6.a;
                StringBuilder sbL = AbstractC1329Mu.l("WALLPAPER player error ", i, enumC3991en.O, " what=", " extra=");
                sbL.append(i2);
                AbstractC3806e6.c(sbL.toString());
                c2195Vc1.d = null;
                if (c2195Vc1.e == enumC3991en) {
                    c2195Vc1.e = null;
                }
                if (!c2195Vc1.F) {
                    c2195Vc1.F = true;
                    C3724dn c3724dn = c2195Vc1.s;
                    if (c3724dn != null) {
                        AbstractC5030if3.f(c2195Vc1.x, AbstractC5651l00.b, 0, new C1467Oc1(c3724dn, mayaWallpaperService, c2195Vc1, null), 2);
                    }
                }
                break;
            case 1:
                AbstractC9301yc3.c((MediaPlayer[]) this.b, (InterfaceC6123mk1) this.c);
                ((InterfaceC6123mk1) this.d).setValue(Boolean.TRUE);
                break;
            default:
                TK2 tk2 = (TK2) this.c;
                if (tk2.c == mediaPlayer) {
                    UK2 uk2 = (UK2) this.d;
                    boolean z = tk2 == uk2.V;
                    boolean z2 = tk2.f;
                    String str = uk2.R;
                    StringBuilder sb = new StringBuilder("AVATAR player error clip=");
                    EnumC3991en enumC3991en2 = (EnumC3991en) this.b;
                    NK.i(i, enumC3991en2.O, " what=", " extra=", sb);
                    sb.append(i2);
                    sb.append(" front=");
                    sb.append(z);
                    sb.append(" loading=");
                    sb.append(z2);
                    sb.append(" slot=");
                    sb.append(tk2.b);
                    sb.append(" ");
                    sb.append(str);
                    AbstractC3806e6.c(sb.toString());
                    uk2.e(tk2);
                    if (!z) {
                        uk2.b(enumC3991en2, SystemClock.uptimeMillis());
                    } else {
                        InterfaceC0035Ai0 interfaceC0035Ai0 = uk2.P;
                        if (interfaceC0035Ai0 != null) {
                            interfaceC0035Ai0.a();
                        }
                    }
                }
                break;
        }
        return true;
    }

    public /* synthetic */ C9299yc1(EnumC3991en enumC3991en, TK2 tk2, UK2 uk2) {
        this.a = 2;
        this.c = tk2;
        this.b = enumC3991en;
        this.d = uk2;
    }
}
