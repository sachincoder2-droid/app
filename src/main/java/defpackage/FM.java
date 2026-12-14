package defpackage;

import android.graphics.ColorSpace;
import java.util.function.DoubleUnaryOperator;

/* JADX INFO: loaded from: classes.dex */
public abstract class FM {
    public static final ColorSpace a(CM cm) {
        ColorSpace.Rgb.TransferParameters transferParameters;
        ColorSpace.Rgb rgb;
        if (AbstractC2894ag3.b(cm, GM.c)) {
            return ColorSpace.get(ColorSpace.Named.SRGB);
        }
        if (AbstractC2894ag3.b(cm, GM.o)) {
            return ColorSpace.get(ColorSpace.Named.ACES);
        }
        if (AbstractC2894ag3.b(cm, GM.p)) {
            return ColorSpace.get(ColorSpace.Named.ACESCG);
        }
        if (AbstractC2894ag3.b(cm, GM.m)) {
            return ColorSpace.get(ColorSpace.Named.ADOBE_RGB);
        }
        if (AbstractC2894ag3.b(cm, GM.h)) {
            return ColorSpace.get(ColorSpace.Named.BT2020);
        }
        if (AbstractC2894ag3.b(cm, GM.g)) {
            return ColorSpace.get(ColorSpace.Named.BT709);
        }
        if (AbstractC2894ag3.b(cm, GM.r)) {
            return ColorSpace.get(ColorSpace.Named.CIE_LAB);
        }
        if (AbstractC2894ag3.b(cm, GM.q)) {
            return ColorSpace.get(ColorSpace.Named.CIE_XYZ);
        }
        if (AbstractC2894ag3.b(cm, GM.i)) {
            return ColorSpace.get(ColorSpace.Named.DCI_P3);
        }
        if (AbstractC2894ag3.b(cm, GM.j)) {
            return ColorSpace.get(ColorSpace.Named.DISPLAY_P3);
        }
        if (AbstractC2894ag3.b(cm, GM.e)) {
            return ColorSpace.get(ColorSpace.Named.EXTENDED_SRGB);
        }
        if (AbstractC2894ag3.b(cm, GM.f)) {
            return ColorSpace.get(ColorSpace.Named.LINEAR_EXTENDED_SRGB);
        }
        if (AbstractC2894ag3.b(cm, GM.d)) {
            return ColorSpace.get(ColorSpace.Named.LINEAR_SRGB);
        }
        if (AbstractC2894ag3.b(cm, GM.k)) {
            return ColorSpace.get(ColorSpace.Named.NTSC_1953);
        }
        if (AbstractC2894ag3.b(cm, GM.n)) {
            return ColorSpace.get(ColorSpace.Named.PRO_PHOTO_RGB);
        }
        if (AbstractC2894ag3.b(cm, GM.l)) {
            return ColorSpace.get(ColorSpace.Named.SMPTE_C);
        }
        if (!(cm instanceof C4448gV1)) {
            return ColorSpace.get(ColorSpace.Named.SRGB);
        }
        C4448gV1 c4448gV1 = (C4448gV1) cm;
        float[] fArrA = c4448gV1.d.a();
        AE2 ae2 = c4448gV1.g;
        if (ae2 != null) {
            transferParameters = new ColorSpace.Rgb.TransferParameters(ae2.b, ae2.c, ae2.d, ae2.e, ae2.f, ae2.g, ae2.a);
        } else {
            transferParameters = null;
        }
        if (transferParameters != null) {
            rgb = new ColorSpace.Rgb(cm.a, c4448gV1.h, fArrA, transferParameters);
        } else {
            String str = cm.a;
            final C4180fV1 c4180fV1 = c4448gV1.l;
            final int i = 0;
            DoubleUnaryOperator doubleUnaryOperator = new DoubleUnaryOperator(c4180fV1, i) { // from class: DM
                public final /* synthetic */ int a;
                public final /* synthetic */ InterfaceC0139Bi0 b;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.a = i;
                    this.b = (InterfaceC0139Bi0) c4180fV1;
                }

                @Override // java.util.function.DoubleUnaryOperator
                public final double applyAsDouble(double d) {
                    switch (this.a) {
                        case 0:
                            return ((Number) this.b.k(Double.valueOf(d))).doubleValue();
                        default:
                            return ((Number) this.b.k(Double.valueOf(d))).doubleValue();
                    }
                }
            };
            final C4180fV1 c4180fV2 = c4448gV1.o;
            final int i2 = 1;
            C4448gV1 c4448gV2 = (C4448gV1) cm;
            rgb = new ColorSpace.Rgb(str, c4448gV1.h, fArrA, doubleUnaryOperator, new DoubleUnaryOperator(c4180fV2, i2) { // from class: DM
                public final /* synthetic */ int a;
                public final /* synthetic */ InterfaceC0139Bi0 b;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    this.a = i2;
                    this.b = (InterfaceC0139Bi0) c4180fV2;
                }

                @Override // java.util.function.DoubleUnaryOperator
                public final double applyAsDouble(double d) {
                    switch (this.a) {
                        case 0:
                            return ((Number) this.b.k(Double.valueOf(d))).doubleValue();
                        default:
                            return ((Number) this.b.k(Double.valueOf(d))).doubleValue();
                    }
                }
            }, c4448gV2.e, c4448gV2.f);
        }
        return rgb;
    }

    public static final CM b(final ColorSpace colorSpace) {
        C7926tU2 c7926tU2;
        int id = colorSpace.getId();
        if (id == ColorSpace.Named.SRGB.ordinal()) {
            return GM.c;
        }
        if (id == ColorSpace.Named.ACES.ordinal()) {
            return GM.o;
        }
        if (id == ColorSpace.Named.ACESCG.ordinal()) {
            return GM.p;
        }
        if (id == ColorSpace.Named.ADOBE_RGB.ordinal()) {
            return GM.m;
        }
        if (id == ColorSpace.Named.BT2020.ordinal()) {
            return GM.h;
        }
        if (id == ColorSpace.Named.BT709.ordinal()) {
            return GM.g;
        }
        if (id == ColorSpace.Named.CIE_LAB.ordinal()) {
            return GM.r;
        }
        if (id == ColorSpace.Named.CIE_XYZ.ordinal()) {
            return GM.q;
        }
        if (id == ColorSpace.Named.DCI_P3.ordinal()) {
            return GM.i;
        }
        if (id == ColorSpace.Named.DISPLAY_P3.ordinal()) {
            return GM.j;
        }
        if (id == ColorSpace.Named.EXTENDED_SRGB.ordinal()) {
            return GM.e;
        }
        if (id == ColorSpace.Named.LINEAR_EXTENDED_SRGB.ordinal()) {
            return GM.f;
        }
        if (id == ColorSpace.Named.LINEAR_SRGB.ordinal()) {
            return GM.d;
        }
        if (id == ColorSpace.Named.NTSC_1953.ordinal()) {
            return GM.k;
        }
        if (id == ColorSpace.Named.PRO_PHOTO_RGB.ordinal()) {
            return GM.n;
        }
        if (id == ColorSpace.Named.SMPTE_C.ordinal()) {
            return GM.l;
        }
        if (!(colorSpace instanceof ColorSpace.Rgb)) {
            return GM.c;
        }
        ColorSpace.Rgb rgb = (ColorSpace.Rgb) colorSpace;
        ColorSpace.Rgb.TransferParameters transferParameters = rgb.getTransferParameters();
        if (rgb.getWhitePoint().length == 3) {
            float f = rgb.getWhitePoint()[0];
            float f2 = rgb.getWhitePoint()[1];
            float f3 = f + f2 + rgb.getWhitePoint()[2];
            c7926tU2 = new C7926tU2(f / f3, f2 / f3);
        } else {
            c7926tU2 = new C7926tU2(rgb.getWhitePoint()[0], rgb.getWhitePoint()[1]);
        }
        C7926tU2 c7926tU3 = c7926tU2;
        AE2 ae2 = transferParameters != null ? new AE2(transferParameters.g, transferParameters.a, transferParameters.b, transferParameters.c, transferParameters.d, transferParameters.e, transferParameters.f) : null;
        String name = rgb.getName();
        float[] primaries = rgb.getPrimaries();
        float[] transform = rgb.getTransform();
        final int i = 0;
        InterfaceC9407z10 interfaceC9407z10 = new InterfaceC9407z10() { // from class: EM
            @Override // defpackage.InterfaceC9407z10
            public final double d(double d) {
                switch (i) {
                    case 0:
                        return ((ColorSpace.Rgb) colorSpace).getOetf().applyAsDouble(d);
                    default:
                        return ((ColorSpace.Rgb) colorSpace).getEotf().applyAsDouble(d);
                }
            }
        };
        final int i2 = 1;
        return new C4448gV1(name, primaries, c7926tU3, transform, interfaceC9407z10, new InterfaceC9407z10() { // from class: EM
            @Override // defpackage.InterfaceC9407z10
            public final double d(double d) {
                switch (i2) {
                    case 0:
                        return ((ColorSpace.Rgb) colorSpace).getOetf().applyAsDouble(d);
                    default:
                        return ((ColorSpace.Rgb) colorSpace).getEotf().applyAsDouble(d);
                }
            }
        }, colorSpace.getMinValue(0), colorSpace.getMaxValue(0), ae2, rgb.getId());
    }
}
