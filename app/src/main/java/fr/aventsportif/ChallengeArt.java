package fr.aventsportif;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.view.View;

final class ChallengeArt extends View {
    private final int day;
    private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);

    ChallengeArt(Context context, int day) {
        super(context);
        this.day = day;
    }

    @Override protected void onMeasure(int widthSpec, int heightSpec) {
        int width = MeasureSpec.getSize(widthSpec);
        setMeasuredDimension(width, Math.round(width * 0.62f));
    }

    @Override protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        float sx = getWidth() / 600f;
        float sy = getHeight() / 372f;
        canvas.save();
        canvas.scale(sx, sy);
        paint.setColor(getContext().getColor(R.color.art_background));
        paint.setStyle(Paint.Style.FILL);
        canvas.drawRoundRect(0, 0, 600, 372, 28, 28, paint);

        paint.setColor(getContext().getColor(R.color.art_accent));
        paint.setTextSize(34);
        paint.setTypeface(android.graphics.Typeface.create("sans-serif", android.graphics.Typeface.BOLD));
        canvas.drawText(String.format(java.util.Locale.FRENCH, "%02d", day), 36, 57, paint);
        star(canvas, 520, 80, 14);
        star(canvas, 76, 250, 10);
        star(canvas, 492, 260, 8);

        paint.setColor(getContext().getColor(R.color.art_ink));
        paint.setStrokeWidth(15);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setStyle(Paint.Style.STROKE);
        canvas.drawLine(130, 316, 470, 316, paint);

        // A small set of poses makes the movement recognizable; the day badge identifies each illustration.
        if (day == 3 || day == 5 || day == 15 || day == 17 || day == 21) {
            figure(canvas, 175, 192, 230, 207, 345, 226, 390, 283,
                    430, 298, 256, 258, 240, 300, 360, 250, 385, 300);
        } else if (day == 7 || day == 11 || day == 12 || day == 19) {
            figure(canvas, 186, 258, 236, 264, 314, 254, 365, 241,
                    414, 299, 251, 288, 220, 301, 345, 272, 328, 300);
        } else if (day == 4 || day == 13 || day == 18 || day == 22) {
            figure(canvas, 285, 105, 290, 143, 302, 209, 250, 254,
                    195, 297, 245, 163, 205, 190, 350, 252, 415, 297);
        } else if (day == 2 || day == 9 || day == 14 || day == 20 || day == 23 || day == 24) {
            figure(canvas, 295, 106, 300, 145, 300, 215, 260, 249,
                    235, 299, 250, 170, 210, 170, 345, 251, 370, 299);
        } else {
            figure(canvas, 300, 76, 300, 115, 300, 200, 270, 250,
                    260, 299, 250, 160, 220, 195, 330, 250, 345, 299);
        }
        paint.setStyle(Paint.Style.FILL);
        canvas.restore();
    }

    private void figure(Canvas canvas, float hx, float hy, float sx, float sy,
                        float hipX, float hipY, float kneeX, float kneeY, float footX, float footY,
                        float elbowX, float elbowY, float handX, float handY,
                        float knee2X, float knee2Y, float foot2X, float foot2Y) {
        canvas.drawCircle(hx, hy, 22, paint);
        line(canvas, sx, sy, hipX, hipY);
        line(canvas, hipX, hipY, kneeX, kneeY, footX, footY);
        line(canvas, hipX, hipY, knee2X, knee2Y, foot2X, foot2Y);
        line(canvas, sx, sy, elbowX, elbowY, handX, handY);
        line(canvas, sx, sy, sx + (sx - elbowX) * 0.7f, elbowY,
                sx + (sx - handX) * 0.7f, handY);
    }

    private void line(Canvas canvas, float... coordinates) {
        Path path = new Path();
        path.moveTo(coordinates[0], coordinates[1]);
        for (int i = 2; i < coordinates.length; i += 2) {
            path.lineTo(coordinates[i], coordinates[i + 1]);
        }
        canvas.drawPath(path, paint);
    }

    private void star(Canvas canvas, float x, float y, float size) {
        paint.setStrokeWidth(4);
        paint.setStrokeCap(Paint.Cap.ROUND);
        canvas.drawLine(x - size, y, x + size, y, paint);
        canvas.drawLine(x, y - size, x, y + size, paint);
    }
}
