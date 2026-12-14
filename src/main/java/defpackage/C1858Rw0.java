package defpackage;

import android.graphics.ImageDecoder;

/* JADX INFO: renamed from: Rw0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class C1858Rw0 implements ImageDecoder.OnHeaderDecodedListener {
    @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
    public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
        C5911ly1 c5911ly1;
        imageDecoder.setAllocator(1);
        int width = imageInfo.getSize().getWidth();
        int height = imageInfo.getSize().getHeight();
        if (width <= 0 || height <= 0) {
            c5911ly1 = new C5911ly1(1, 1);
        } else {
            int iMax = Math.max(width, height);
            if (iMax <= 1536) {
                c5911ly1 = new C5911ly1(Integer.valueOf(width), Integer.valueOf(height));
            } else {
                float f = 1536 / iMax;
                int i = (int) (width * f);
                if (i < 1) {
                    i = 1;
                }
                int i2 = (int) (height * f);
                c5911ly1 = new C5911ly1(Integer.valueOf(i), Integer.valueOf(i2 >= 1 ? i2 : 1));
            }
        }
        int iIntValue = ((Number) c5911ly1.O).intValue();
        int iIntValue2 = ((Number) c5911ly1.P).intValue();
        if (iIntValue == imageInfo.getSize().getWidth() && iIntValue2 == imageInfo.getSize().getHeight()) {
            return;
        }
        imageDecoder.setTargetSize(iIntValue, iIntValue2);
    }
}
