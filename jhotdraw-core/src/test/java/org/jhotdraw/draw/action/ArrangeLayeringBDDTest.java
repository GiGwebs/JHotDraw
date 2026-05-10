/*
 * Copyright (C) 2026 JHotDraw.
 *
 * This library is free software; you can redistribute it and/or
 * modify it under the terms of the GNU Lesser General Public
 * License as published by the Free Software Foundation; either
 * version 2.1 of the License, or (at your option) any later version.
 */
package org.jhotdraw.draw.action;

import com.tngtech.jgiven.Stage;
import com.tngtech.jgiven.annotation.ScenarioState;
import com.tngtech.jgiven.testng.ScenarioTest;
import com.tngtech.jgiven.testng.ScenarioTestListener;
import java.util.Arrays;
import java.util.List;
import org.jhotdraw.draw.DefaultDrawing;
import org.jhotdraw.draw.DefaultDrawingView;
import org.jhotdraw.draw.Drawing;
import org.jhotdraw.draw.figure.Figure;
import org.jhotdraw.draw.figure.RectangleFigure;
import static com.tngtech.jgiven.annotation.ScenarioState.Resolution.NAME;
import static org.assertj.core.api.Assertions.assertThat;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(ScenarioTestListener.class)
public class ArrangeLayeringBDDTest
        extends ScenarioTest<ArrangeLayeringBDDTest.GivenArrangeLayering,
        ArrangeLayeringBDDTest.WhenArrangeLayering,
        ArrangeLayeringBDDTest.ThenArrangeLayering> {

    @Test
    public void send_to_back_preserves_relative_order_independent_of_selection_order() {
        given().a_drawing_with_overlapping_figures()
                .and().the_user_selected_front_before_middle();

        when().the_user_sends_the_selection_to_back();

        then().the_selected_figures_are_behind_the_unselected_figures()
                .and().their_relative_drawing_order_is_preserved();
    }

    public static class GivenArrangeLayering extends Stage<GivenArrangeLayering> {

        @ScenarioState(resolution = NAME)
        Drawing drawing;
        @ScenarioState(resolution = NAME)
        DefaultDrawingView view;
        @ScenarioState(resolution = NAME)
        Figure back;
        @ScenarioState(resolution = NAME)
        Figure middle;
        @ScenarioState(resolution = NAME)
        Figure front;
        @ScenarioState(resolution = NAME)
        Figure top;

        public GivenArrangeLayering a_drawing_with_overlapping_figures() {
            back = rectangle();
            middle = rectangle();
            front = rectangle();
            top = rectangle();
            drawing = new DefaultDrawing();
            drawing.add(back);
            drawing.add(middle);
            drawing.add(front);
            drawing.add(top);
            view = new DefaultDrawingView();
            view.setDrawing(drawing);
            return self();
        }

        public GivenArrangeLayering the_user_selected_front_before_middle() {
            view.addToSelection(Arrays.asList(front, middle));
            return self();
        }
    }

    public static class WhenArrangeLayering extends Stage<WhenArrangeLayering> {

        @ScenarioState(resolution = NAME)
        DefaultDrawingView view;

        public WhenArrangeLayering the_user_sends_the_selection_to_back() {
            SendToBackAction.sendToBack(view, view.getSelectedFigures());
            return self();
        }
    }

    public static class ThenArrangeLayering extends Stage<ThenArrangeLayering> {

        @ScenarioState(resolution = NAME)
        Drawing drawing;
        @ScenarioState(resolution = NAME)
        Figure back;
        @ScenarioState(resolution = NAME)
        Figure middle;
        @ScenarioState(resolution = NAME)
        Figure front;
        @ScenarioState(resolution = NAME)
        Figure top;

        public ThenArrangeLayering the_selected_figures_are_behind_the_unselected_figures() {
            List<Figure> children = drawing.getChildren();
            assertThat(children.indexOf(middle)).isEqualTo(0);
            assertThat(children.indexOf(front)).isEqualTo(1);
            return self();
        }

        public ThenArrangeLayering their_relative_drawing_order_is_preserved() {
            assertThat(drawing.getChildren()).containsExactly(middle, front, back, top);
            return self();
        }
    }

    private static Figure rectangle() {
        return new RectangleFigure(0, 0, 10, 10);
    }
}
