package defpackage;

/* JADX INFO: renamed from: oi, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C6648oi implements InterfaceC6916pi, InterfaceC7451ri {
    public final /* synthetic */ int O;
    public float P;

    public C6648oi(int i) {
        this.O = i;
        switch (i) {
            case 1:
                this.P = 0;
                break;
            case 2:
                this.P = 0;
                break;
            case 3:
                this.P = 0;
                break;
            case 4:
                break;
            default:
                this.P = 0;
                break;
        }
    }

    public static float a(int i, int i2, float[] fArr) {
        if (i2 <= 0) {
            return 0.0f;
        }
        int i3 = i + i2;
        double d = 0.0d;
        while (i < i3) {
            float f = fArr[i];
            d += (double) (f * f);
            i++;
        }
        return (float) Math.sqrt(d / ((double) i2));
    }

    @Override // defpackage.InterfaceC6916pi, defpackage.InterfaceC7451ri
    public float b() {
        switch (this.O) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return this.P;
    }

    @Override // defpackage.InterfaceC6916pi
    public void j(GY gy, int i, int[] iArr, EnumC8144uI0 enumC8144uI0, int[] iArr2) {
        switch (this.O) {
            case 0:
                if (enumC8144uI0 != EnumC8144uI0.O) {
                    AbstractC8255ui.a(i, iArr, iArr2, true);
                } else {
                    AbstractC8255ui.a(i, iArr, iArr2, false);
                }
                break;
            case 1:
                if (enumC8144uI0 != EnumC8144uI0.O) {
                    AbstractC8255ui.d(i, iArr, iArr2, true);
                } else {
                    AbstractC8255ui.d(i, iArr, iArr2, false);
                }
                break;
            case 2:
                if (enumC8144uI0 != EnumC8144uI0.O) {
                    AbstractC8255ui.e(i, iArr, iArr2, true);
                } else {
                    AbstractC8255ui.e(i, iArr, iArr2, false);
                }
                break;
            default:
                if (enumC8144uI0 != EnumC8144uI0.O) {
                    AbstractC8255ui.f(i, iArr, iArr2, true);
                } else {
                    AbstractC8255ui.f(i, iArr, iArr2, false);
                }
                break;
        }
    }

    @Override // defpackage.InterfaceC7451ri
    public void o(GY gy, int i, int[] iArr, int[] iArr2) {
        switch (this.O) {
            case 0:
                AbstractC8255ui.a(i, iArr, iArr2, false);
                break;
            case 1:
                AbstractC8255ui.d(i, iArr, iArr2, false);
                break;
            case 2:
                AbstractC8255ui.e(i, iArr, iArr2, false);
                break;
            default:
                AbstractC8255ui.f(i, iArr, iArr2, false);
                break;
        }
    }

    public String toString() {
        switch (this.O) {
            case 0:
                return "Arrangement#Center";
            case 1:
                return "Arrangement#SpaceAround";
            case 2:
                return "Arrangement#SpaceBetween";
            case 3:
                return "Arrangement#SpaceEvenly";
            default:
                return super.toString();
        }
    }
}
