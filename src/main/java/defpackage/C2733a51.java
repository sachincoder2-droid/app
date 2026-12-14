package defpackage;

import android.content.Context;
import com.getmaya.android.MainActivity;
import com.getmaya.android.R;
import com.getmaya.android.core.MayaForegroundService;

/* JADX INFO: renamed from: a51, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C2733a51 extends AbstractC2352Wp2 implements InterfaceC0555Fi0 {
    public MayaForegroundService S;
    public InterfaceC5835lg0 T;
    public E8 U;
    public int V;
    public final /* synthetic */ InterfaceC5835lg0 W;
    public final /* synthetic */ MayaForegroundService X;
    public final /* synthetic */ E8 Y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2733a51(InterfaceC5835lg0 interfaceC5835lg0, MayaForegroundService mayaForegroundService, InterfaceC4174fU interfaceC4174fU) {
        super(2, interfaceC4174fU);
        E8 e8 = E8.a;
        this.W = interfaceC5835lg0;
        this.X = mayaForegroundService;
        this.Y = e8;
    }

    @Override // defpackage.InterfaceC0555Fi0
    public final Object j(Object obj, Object obj2) {
        return ((C2733a51) r((InterfaceC4174fU) obj2, (WU) obj)).u(UG2.a);
    }

    @Override // defpackage.AbstractC5337jp
    public final InterfaceC4174fU r(InterfaceC4174fU interfaceC4174fU, Object obj) {
        return new C2733a51(this.W, this.X, interfaceC4174fU);
    }

    /* JADX WARN: Code duplicated, block: B:33:0x010e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0111  */
    /* JADX WARN: Code duplicated, block: B:37:0x011b  */
    /* JADX WARN: Code duplicated, block: B:45:0x014a  */
    /* JADX WARN: Code duplicated, block: B:47:0x01a6  */
    @Override // defpackage.AbstractC5337jp
    public final Object u(Object obj) {
        InterfaceC5835lg0 interfaceC5835lg0;
        InterfaceC5835lg0 interfaceC5835lg1;
        MayaForegroundService mayaForegroundService;
        MayaForegroundService mayaForegroundService2;
        E8 e8;
        String strI2;
        C3937eb1 c3937eb1;
        C4765hg0 c4765hg0;
        String str;
        String strC;
        String strI3;
        C3937eb1 c3937eb2;
        XU xu = XU.O;
        int i = this.V;
        if (i == 0) {
            Gg3.i(obj);
            interfaceC5835lg0 = this.W;
            if (interfaceC5835lg0 instanceof C5032ig0) {
                mayaForegroundService2 = this.X;
                if (mayaForegroundService2.P != null) {
                    E8 e9 = this.Y;
                    this.S = mayaForegroundService2;
                    this.T = interfaceC5835lg0;
                    this.U = e9;
                    this.V = 1;
                    if (mayaForegroundService2.B1(6000L, this) == xu) {
                        return xu;
                    }
                    e8 = e9;
                    C5032ig0 c5032ig0 = (C5032ig0) interfaceC5835lg0;
                    C3426cg0 c3426cg0 = c5032ig0.a;
                    C5911ly1 c5911ly1 = new C5911ly1("name", c3426cg0.c);
                    C5911ly1 c5911ly2 = new C5911ly1("folder", c3426cg0.a.b);
                    int i2 = c5032ig0.b;
                    e8.getClass();
                    C5911ly1[] c5911ly1Arr = {c5911ly1, c5911ly2, new C5911ly1("reason", E8.b(i2)), new C5911ly1("found", String.valueOf(c5032ig0.e)), new C5911ly1("album", AbstractC5868ln2.v0(c5032ig0.a.d, '/'))};
                    GD0 gd0 = MayaForegroundService.T5;
                    mayaForegroundService2.getClass();
                    strI2 = MayaForegroundService.I2("serviceAlbumStopped", c5911ly1Arr);
                    if (strI2 != null) {
                        C3937eb1.z0(c3937eb1, strI2, false, false, 6);
                    }
                }
            } else if (interfaceC5835lg0 instanceof C4765hg0) {
                MayaForegroundService mayaForegroundService3 = this.X;
                if (mayaForegroundService3.P != null) {
                    this.S = mayaForegroundService3;
                    this.T = interfaceC5835lg0;
                    this.V = 2;
                    if (mayaForegroundService3.B1(6000L, this) == xu) {
                        return xu;
                    }
                    interfaceC5835lg1 = interfaceC5835lg0;
                    mayaForegroundService = mayaForegroundService3;
                    c4765hg0 = (C4765hg0) interfaceC5835lg1;
                    C3426cg0 c3426cg1 = c4765hg0.a;
                    C5911ly1 c5911ly3 = new C5911ly1("name", c3426cg1.c);
                    C5911ly1 c5911ly4 = new C5911ly1("folder", c3426cg1.a.b);
                    C5911ly1 c5911ly5 = new C5911ly1("found", String.valueOf(c4765hg0.c));
                    C5911ly1 c5911ly6 = new C5911ly1("album", AbstractC5868ln2.v0(c4765hg0.a.d, '/'));
                    C5911ly1 c5911ly7 = new C5911ly1("count", String.valueOf(c4765hg0.d));
                    C3302cC2 c3302cC2 = C3302cC2.a;
                    if (c4765hg0.d > 0) {
                        str = "serviceGalleryOpening";
                    } else {
                        str = "serviceGalleryEmpty";
                    }
                    strC = C3302cC2.c(str, new C5911ly1[0]);
                    if (strC == null) {
                        strC = "";
                    }
                    C5911ly1[] c5911ly1Arr2 = {c5911ly3, c5911ly4, c5911ly5, c5911ly6, c5911ly7, new C5911ly1("outcome", strC)};
                    GD0 gd1 = MayaForegroundService.T5;
                    mayaForegroundService.getClass();
                    strI3 = MayaForegroundService.I2("serviceAlbumDone", c5911ly1Arr2);
                    if (strI3 != null) {
                        C3937eb1.z0(c3937eb2, strI3, false, false, 6);
                    }
                    if (((C4765hg0) this.W).d > 0) {
                        C2544Yl2 c2544Yl2 = AbstractC8125uD1.a;
                        Context applicationContext = this.X.getApplicationContext();
                        C3426cg0 c3426cg2 = ((C4765hg0) this.W).a;
                        AbstractC8125uD1.b(applicationContext, c3426cg2.b, c3426cg2.d);
                        MayaForegroundService mayaForegroundService4 = this.X;
                        MayaForegroundService.d0(mayaForegroundService4, 7343, AbstractC8765wc3.h(mayaForegroundService4, R.string.system_faces_photos_title, ((C4765hg0) this.W).a.c), AbstractC8765wc3.h(this.X, R.string.system_faces_album_done, String.valueOf(((C4765hg0) this.W).d), AbstractC5868ln2.v0(((C4765hg0) this.W).a.d, '/')));
                        C7324rE0 c7324rE0 = MainActivity.n0;
                        if (MainActivity.o0) {
                            C2544Yl2 c2544Yl3 = MainActivity.p0;
                            c2544Yl3.getClass();
                            c2544Yl3.j(null, "photos_of");
                        }
                    }
                } else if (((C4765hg0) this.W).d > 0) {
                    C2544Yl2 c2544Yl4 = AbstractC8125uD1.a;
                    Context applicationContext2 = this.X.getApplicationContext();
                    C3426cg0 c3426cg3 = ((C4765hg0) this.W).a;
                    AbstractC8125uD1.b(applicationContext2, c3426cg3.b, c3426cg3.d);
                    MayaForegroundService mayaForegroundService5 = this.X;
                    MayaForegroundService.d0(mayaForegroundService5, 7343, AbstractC8765wc3.h(mayaForegroundService5, R.string.system_faces_photos_title, ((C4765hg0) this.W).a.c), AbstractC8765wc3.h(this.X, R.string.system_faces_album_done, String.valueOf(((C4765hg0) this.W).d), AbstractC5868ln2.v0(((C4765hg0) this.W).a.d, '/')));
                    C7324rE0 c7324rE1 = MainActivity.n0;
                    if (MainActivity.o0) {
                        C2544Yl2 c2544Yl5 = MainActivity.p0;
                        c2544Yl5.getClass();
                        c2544Yl5.j(null, "photos_of");
                    }
                }
            }
        } else if (i == 1) {
            e8 = this.U;
            interfaceC5835lg0 = this.T;
            mayaForegroundService2 = this.S;
            Gg3.i(obj);
            C5032ig0 c5032ig1 = (C5032ig0) interfaceC5835lg0;
            C3426cg0 c3426cg4 = c5032ig1.a;
            C5911ly1 c5911ly8 = new C5911ly1("name", c3426cg4.c);
            C5911ly1 c5911ly9 = new C5911ly1("folder", c3426cg4.a.b);
            int i3 = c5032ig1.b;
            e8.getClass();
            C5911ly1[] c5911ly1Arr3 = {c5911ly8, c5911ly9, new C5911ly1("reason", E8.b(i3)), new C5911ly1("found", String.valueOf(c5032ig1.e)), new C5911ly1("album", AbstractC5868ln2.v0(c5032ig1.a.d, '/'))};
            GD0 gd2 = MayaForegroundService.T5;
            mayaForegroundService2.getClass();
            strI2 = MayaForegroundService.I2("serviceAlbumStopped", c5911ly1Arr3);
            if (strI2 != null && (c3937eb1 = mayaForegroundService2.P) != null) {
                C3937eb1.z0(c3937eb1, strI2, false, false, 6);
            }
        } else {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC5835lg1 = this.T;
            mayaForegroundService = this.S;
            Gg3.i(obj);
            c4765hg0 = (C4765hg0) interfaceC5835lg1;
            C3426cg0 c3426cg5 = c4765hg0.a;
            C5911ly1 c5911ly10 = new C5911ly1("name", c3426cg5.c);
            C5911ly1 c5911ly11 = new C5911ly1("folder", c3426cg5.a.b);
            C5911ly1 c5911ly12 = new C5911ly1("found", String.valueOf(c4765hg0.c));
            C5911ly1 c5911ly13 = new C5911ly1("album", AbstractC5868ln2.v0(c4765hg0.a.d, '/'));
            C5911ly1 c5911ly14 = new C5911ly1("count", String.valueOf(c4765hg0.d));
            C3302cC2 c3302cC3 = C3302cC2.a;
            if (c4765hg0.d > 0) {
                str = "serviceGalleryOpening";
            } else {
                str = "serviceGalleryEmpty";
            }
            strC = C3302cC2.c(str, new C5911ly1[0]);
            if (strC == null) {
                strC = "";
            }
            C5911ly1[] c5911ly1Arr4 = {c5911ly10, c5911ly11, c5911ly12, c5911ly13, c5911ly14, new C5911ly1("outcome", strC)};
            GD0 gd3 = MayaForegroundService.T5;
            mayaForegroundService.getClass();
            strI3 = MayaForegroundService.I2("serviceAlbumDone", c5911ly1Arr4);
            if (strI3 != null && (c3937eb2 = mayaForegroundService.P) != null) {
                C3937eb1.z0(c3937eb2, strI3, false, false, 6);
            }
            if (((C4765hg0) this.W).d > 0) {
                C2544Yl2 c2544Yl6 = AbstractC8125uD1.a;
                Context applicationContext3 = this.X.getApplicationContext();
                C3426cg0 c3426cg6 = ((C4765hg0) this.W).a;
                AbstractC8125uD1.b(applicationContext3, c3426cg6.b, c3426cg6.d);
                MayaForegroundService mayaForegroundService6 = this.X;
                MayaForegroundService.d0(mayaForegroundService6, 7343, AbstractC8765wc3.h(mayaForegroundService6, R.string.system_faces_photos_title, ((C4765hg0) this.W).a.c), AbstractC8765wc3.h(this.X, R.string.system_faces_album_done, String.valueOf(((C4765hg0) this.W).d), AbstractC5868ln2.v0(((C4765hg0) this.W).a.d, '/')));
                C7324rE0 c7324rE2 = MainActivity.n0;
                if (MainActivity.o0) {
                    C2544Yl2 c2544Yl7 = MainActivity.p0;
                    c2544Yl7.getClass();
                    c2544Yl7.j(null, "photos_of");
                }
            }
        }
        return UG2.a;
    }
}
