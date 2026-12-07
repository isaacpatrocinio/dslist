import { Routes } from '@angular/router';
import { GameList } from './games/game-list/game-list';
import { GameDetail } from './games/game-detail/game-detail';

export const routes: Routes = [
  {
    path: "games",
    component: GameList
  },
  {
    path: "games/:id",
    component: GameDetail
  }
];
