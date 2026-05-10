/*
 * Copyright (C) 2026 JHotDraw.
 *
 * This library is free software; you can redistribute it and/or
 * modify it under the terms of the GNU Lesser General Public
 * License as published by the Free Software Foundation; either
 * version 2.1 of the License, or (at your option) any later version.
 */
package org.jhotdraw.draw.action;

import java.util.Arrays;
import org.jhotdraw.draw.DefaultDrawing;
import org.jhotdraw.draw.DefaultDrawingView;
import org.jhotdraw.draw.Drawing;
import org.jhotdraw.draw.figure.Figure;
import org.jhotdraw.draw.figure.RectangleFigure;
import static org.testng.Assert.assertEquals;
import org.testng.annotations.Test;

public class ArrangeLayeringActionNGTest {

    @Test
    public void testBringSelectedFigureToFront() {
        Figure back = rectangle();
        Figure middle = rectangle();
        Figure front = rectangle();
        Drawing drawing = drawingWith(back, middle, front);
        DefaultDrawingView view = viewWithSelection(drawing, middle);

        BringToFrontAction.bringToFront(view, view.getSelectedFigures());

        assertEquals(drawing.getChildren(), Arrays.asList(back, front, middle));
    }

    @Test
    public void testSendSelectedFigureToBack() {
        Figure back = rectangle();
        Figure middle = rectangle();
        Figure front = rectangle();
        Drawing drawing = drawingWith(back, middle, front);
        DefaultDrawingView view = viewWithSelection(drawing, middle);

        SendToBackAction.sendToBack(view, view.getSelectedFigures());

        assertEquals(drawing.getChildren(), Arrays.asList(middle, back, front));
    }

    @Test
    public void testBringMultipleSelectedFiguresToFrontPreservesDrawingOrder() {
        Figure back = rectangle();
        Figure middle = rectangle();
        Figure front = rectangle();
        Figure top = rectangle();
        Drawing drawing = drawingWith(back, middle, front, top);
        DefaultDrawingView view = viewWithSelection(drawing, middle, front);

        BringToFrontAction.bringToFront(view, view.getSelectedFigures());

        assertEquals(drawing.getChildren(), Arrays.asList(back, top, middle, front));
    }

    @Test
    public void testSendMultipleSelectedFiguresToBackPreservesDrawingOrder() {
        Figure back = rectangle();
        Figure middle = rectangle();
        Figure front = rectangle();
        Figure top = rectangle();
        Drawing drawing = drawingWith(back, middle, front, top);
        DefaultDrawingView view = viewWithSelection(drawing, middle, front);

        SendToBackAction.sendToBack(view, view.getSelectedFigures());

        assertEquals(drawing.getChildren(), Arrays.asList(middle, front, back, top));
    }

    @Test
    public void testSendMultipleSelectedFiguresToBackDoesNotDependOnSelectionOrder() {
        Figure back = rectangle();
        Figure middle = rectangle();
        Figure front = rectangle();
        Figure top = rectangle();
        Drawing drawing = drawingWith(back, middle, front, top);
        DefaultDrawingView view = viewWithSelection(drawing, front, middle);

        SendToBackAction.sendToBack(view, view.getSelectedFigures());

        assertEquals(drawing.getChildren(), Arrays.asList(middle, front, back, top));
    }

    private static DefaultDrawingView viewWithSelection(Drawing drawing, Figure... selection) {
        DefaultDrawingView view = new DefaultDrawingView();
        view.setDrawing(drawing);
        view.addToSelection(Arrays.asList(selection));
        return view;
    }

    private static Drawing drawingWith(Figure... figures) {
        Drawing drawing = new DefaultDrawing();
        for (Figure figure : figures) {
            drawing.add(figure);
        }
        return drawing;
    }

    private static Figure rectangle() {
        return new RectangleFigure(0, 0, 10, 10);
    }
}
